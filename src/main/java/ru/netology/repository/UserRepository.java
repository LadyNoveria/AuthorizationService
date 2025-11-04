package ru.netology.repository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import ru.netology.domain.User;
import ru.netology.model.Authorities;

import java.util.Collections;
import java.util.List;

import static ru.netology.model.Authorities.*;

@Repository
public class UserRepository {

    @Value("${authorized.user}")
    private String userFromConfig;
    @Value("${authorized.password}")
    private String passwordFromConfig;

    public List<Authorities> getUserAuthorities(User user) {
        if (userFromConfig.equals(user.getUser()) && passwordFromConfig.equals(user.getPassword())) {
            return List.of(READ, WRITE, DELETE);
        } else {
            return Collections.emptyList();
        }
    }
}
