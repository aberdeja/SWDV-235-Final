package edu.cwi;

import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.OrderItemMapper;
import edu.cwi.data.OrderMapper;
import edu.cwi.data.UserMapper;
import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinJte;
import org.apache.ibatis.session.SqlSession;

import gg.jte.ContentType;
import gg.jte.TemplateEngine;
import gg.jte.resolve.DirectoryCodeResolver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession(true);
        UserMapper userMapper = session.getMapper(UserMapper.class);
        OrderMapper orderMapper = session.getMapper(OrderMapper.class);
        OrderItemMapper orderItemMapper = session.getMapper(OrderItemMapper.class);
        UsersController usersController = new UsersController(userMapper);
        OrdersController ordersController = new OrdersController(userMapper, orderMapper, orderItemMapper);

        Path templateRoot = Paths.get("src/main/resources/templates");
        if (!Files.isDirectory(templateRoot)) {
            templateRoot = Paths.get("final/src/main/resources/templates");
        }

        TemplateEngine templateEngine = TemplateEngine.create(
                new DirectoryCodeResolver(templateRoot),
                Paths.get("target/generated-sources/jte"),
                ContentType.Html
        );
        Javalin app = Javalin.create(config -> {
            config.fileRenderer(new JavalinJte(templateEngine));

            config.routes.get("/", ctx -> ctx.html(
                    "<!doctype html><html><head><title>Online Orders</title></head><body>"
                    + "<h1>Online Orders</h1><p><a href=\"/register\">Register</a></p>"
                    + "<p><a href=\"/login\">Login</a></p></body></html>"));

            config.routes.get("/login", ctx -> ctx.html(
                    "<!doctype html><html lang=\"en\"><head><meta charset=\"UTF-8\"><title>Login</title></head>"
                    + "<body><h1>Login</h1><form method=\"post\" action=\"/login\">"
                    + "<label>Username<input type=\"text\" name=\"username\" required></label>"
                    + "<label>Password<input type=\"password\" name=\"password\" required></label>"
                    + "<button type=\"submit\">Login</button></form>"
                    + "<p><a href=\"/register\">Create an account</a></p></body></html>"));
            config.routes.post("/login", usersController::authenticateUser);

            config.routes.get("/register", ctx -> ctx.html(
                    "<!doctype html><html lang=\"en\"><head><meta charset=\"UTF-8\"><title>Register</title></head>"
                    + "<body><h1>Register</h1><form method=\"post\" action=\"/register\">"
                    + "<label>Username <input type=\"text\" name=\"username\" required></label><br>"
                    + "<label>Email <input type=\"email\" name=\"email\" required></label><br>"
                    + "<label>Password <input type=\"password\" name=\"password\" required></label><br>"
                    + "<label>First Name <input type=\"text\" name=\"firstName\"></label><br>"
                    + "<label>Last Name <input type=\"text\" name=\"lastName\"></label><br>"
                    + "<input type=\"hidden\" name=\"role\" value=\"CUSTOMER\">"
                    + "<button type=\"submit\">Register</button>"
                    + "</form><p><a href=\"/login\">Already have an account? Login</a></p></body></html>"));

            config.routes.beforeMatched("/orders", ctx -> {
                Object role = ctx.cookieStore().get("role");
                if (role == null) {
                    role = ctx.cookieStore().get("user-role");
                }

                String roleValue = role == null ? "" : String.valueOf(role);
                boolean authorized = roleValue.equalsIgnoreCase("user")
                        || roleValue.equalsIgnoreCase("customer")
                        || roleValue.equalsIgnoreCase("admin");

                if (!authorized) {
                    Object cookieUserId = ctx.cookieStore().get("userId");
                    if (cookieUserId == null) {
                        cookieUserId = ctx.cookieStore().get("user-id");
                    }

                    if (cookieUserId != null) {
                        try {
                            edu.cwi.data.User user = userMapper.getById(Long.valueOf(String.valueOf(cookieUserId)));
                            if (user != null) {
                                roleValue = user.getRole() == null ? "" : user.getRole();
                                authorized = roleValue.equalsIgnoreCase("user")
                                        || roleValue.equalsIgnoreCase("customer")
                                        || roleValue.equalsIgnoreCase("admin");
                            }
                        } catch (NumberFormatException ignored) {
                            authorized = false;
                        }
                    }
                }

                if (!authorized) {
                    ctx.redirect("/unauthorized.html");
                }
            });

            config.routes.beforeMatched("/orders/*", ctx -> {
                Object role = ctx.cookieStore().get("role");
                if (role == null) {
                    role = ctx.cookieStore().get("user-role");
                }

                String roleValue = role == null ? "" : String.valueOf(role);
                boolean authorized = roleValue.equalsIgnoreCase("user")
                        || roleValue.equalsIgnoreCase("customer")
                        || roleValue.equalsIgnoreCase("admin");

                if (!authorized) {
                    Object cookieUserId = ctx.cookieStore().get("userId");
                    if (cookieUserId == null) {
                        cookieUserId = ctx.cookieStore().get("user-id");
                    }

                    if (cookieUserId != null) {
                        try {
                            edu.cwi.data.User user = userMapper.getById(Long.valueOf(String.valueOf(cookieUserId)));
                            if (user != null) {
                                roleValue = user.getRole() == null ? "" : user.getRole();
                                authorized = roleValue.equalsIgnoreCase("user")
                                        || roleValue.equalsIgnoreCase("customer")
                                        || roleValue.equalsIgnoreCase("admin");
                            }
                        } catch (NumberFormatException ignored) {
                            authorized = false;
                        }
                    }
                }

                if (!authorized) {
                    ctx.redirect("/unauthorized.html");
                }
            });

            config.routes.post("/orders/create", ordersController::createOrder);
            config.routes.post("/orders/items", ordersController::createOrderItem);
            config.routes.post("/orders/{resourceId}/items", ordersController::createOrderItem);
            config.routes.post("/orders/{resourceId}", ordersController::getOrders);
            config.routes.post("/orders", ordersController::getOrders);
            config.routes.get("/orders/{resourceId}", ordersController::getOrders);
            config.routes.get("/orders", ordersController::getOrders);
            config.routes.get("/unauthorized.html", ctx -> ctx
                    .status(403)
                    .html("<!doctype html><html><body><h1>Unauthorized</h1><p>You do not have permission to view this page.</p></body></html>"));
            config.routes.post("/register", usersController::create);
            config.routes.post("/users", usersController::create);
            config.routes.post("/users/create", usersController::create);
            config.routes.get("/users", usersController::getAll);
            config.routes.get("/users/{resourceId}", usersController::getOne);
            config.routes.delete("/orders/items/{id}", ordersController::deleteOrderItem);
        });

        app.start(Integer.parseInt(System.getenv().getOrDefault("PORT", "7070")));
    }
}
