package edu.cwi.data;

import org.apache.ibatis.annotations.*;

public interface UserMapper {
    @Select("SELECT user_id AS id, username, email, password, role, first_name AS firstName, last_name AS lastName FROM users WHERE username = #{username}")
    User getByUsername(@Param("username") String username);

    @Select("SELECT user_id AS id, username, email, password, role, first_name AS firstName, last_name AS lastName FROM users WHERE user_id = #{id}")
    User getById(@Param("id") Long id);

    @Insert("INSERT INTO users (username, email, password, role, first_name, last_name) VALUES (#{username}, #{email}, #{password}, #{role}, #{firstName}, #{lastName})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "user_id")
    int insert(User user);

    @Select("SELECT user_id AS id, username, email, password, role, first_name AS firstName, last_name AS lastName FROM users")
    java.util.List<User> getAllUsers();
}