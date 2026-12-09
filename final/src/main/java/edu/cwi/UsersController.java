package edu.cwi;

import org.mindrot.jbcrypt.BCrypt;

import org.apache.ibatis.exceptions.PersistenceException;

import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import io.javalin.http.Context;
import io.javalin.http.UnauthorizedResponse;

public class UsersController {
    private final UserMapper userMapper;

    public UsersController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public void authenticateUser(Context ctx) {
        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            ctx.status(400).html("Username and password are required");
            return;
        }

        User user = userMapper.getByUsername(username);

        if (user == null) {
            unauthorized(ctx);
            return;
        }

        boolean passwordMatches;
        try {
            passwordMatches = BCrypt.checkpw(password, user.getPassword());
        } catch (RuntimeException e) {
            passwordMatches = false;
        }

        if (!passwordMatches) {
            unauthorized(ctx);
            return;
        }

        ctx.cookieStore().set("userId", String.valueOf(user.getId()));
        ctx.cookieStore().set("user-id", String.valueOf(user.getId()));
        ctx.cookieStore().set("role", user.getRole());
        ctx.cookieStore().set("user-role", user.getRole());
        ctx.redirect("/orders");
    }

    private void unauthorized(Context ctx) {
        ctx.cookieStore().clear();
        throw new UnauthorizedResponse("Invalid username or password");
    }

    public void create(Context ctx) {
        User submittedUser;
        String contentType = ctx.header("Content-Type");

        if (contentType != null && contentType.toLowerCase().contains("application/x-www-form-urlencoded")) {
            submittedUser = new User();
            submittedUser.setUsername(ctx.formParam("username"));
            submittedUser.setEmail(ctx.formParam("email"));
            submittedUser.setPassword(ctx.formParam("password"));
            submittedUser.setFirstName(ctx.formParam("firstName"));
            submittedUser.setLastName(ctx.formParam("lastName"));
            submittedUser.setRole(ctx.formParam("role") == null ? "CUSTOMER" : ctx.formParam("role"));
        } else {
            submittedUser = ctx.bodyAsClass(User.class);
        }

        if (submittedUser.getUsername() == null || submittedUser.getUsername().isBlank()
                || submittedUser.getEmail() == null || submittedUser.getEmail().isBlank()
                || submittedUser.getPassword() == null || submittedUser.getPassword().isBlank()) {
            ctx.status(400).json(java.util.Map.of("error", "Username, email, and password are required"));
            return;
        }

        submittedUser.setPassword(BCrypt.hashpw(submittedUser.getPassword(), BCrypt.gensalt()));
        if (submittedUser.getRole() == null || submittedUser.getRole().isBlank()) {
            submittedUser.setRole("user");
        }

        if (userMapper.getByUsername(submittedUser.getUsername()) != null) {
            ctx.status(409).json(java.util.Map.of("error", "Username already exists"));
            return;
        }

        try {
            int insertedRows = userMapper.insert(submittedUser);
            if (insertedRows == 0 || submittedUser.getId() == null) {
                ctx.status(500).json(java.util.Map.of("error", "Unable to create user"));
                return;
            }

            ctx.cookieStore().set("userId", String.valueOf(submittedUser.getId()));
            ctx.cookieStore().set("user-id", String.valueOf(submittedUser.getId()));
            ctx.cookieStore().set("role", submittedUser.getRole());
            ctx.cookieStore().set("user-role", submittedUser.getRole());
            ctx.redirect("/orders");
        } catch (PersistenceException e) {
            ctx.status(409).json(java.util.Map.of("error", "Username or email already exists"));
        }
    }

    public void getAll(Context ctx) {
        ctx.json(userMapper.getAllUsers());
    }

    public void getOne(Context ctx) {
        try {
            Long userId = Long.valueOf(ctx.pathParam("resourceId"));
            User user = userMapper.getById(userId);

            if (user == null) {
                ctx.status(404).json(java.util.Map.of("error", "User not found"));
                return;
            }

            ctx.json(user);
        } catch (NumberFormatException e) {
            ctx.status(400).json(java.util.Map.of("error", "Invalid user ID"));
        }
    }
}