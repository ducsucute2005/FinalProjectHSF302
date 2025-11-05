package org.example.hsf302_leducsu.service;

import jakarta.annotation.PostConstruct;
import org.example.hsf302_leducsu.entity.UserAccount;
import org.example.hsf302_leducsu.repository.UserAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserAccountService {
    @Autowired
    private UserAccountRepository userAccountRepository;

    public Optional<UserAccount> login(String username) {
        return userAccountRepository.findByUsername(username);
    }
    public UserAccount save(UserAccount user) {
        return userAccountRepository.save(user);
    }

    public Optional<UserAccount> validateLogin(String username, String password) {
        return login(username)
                .filter(acc -> acc.getPassword().equals(password));
    }



    @PostConstruct
    public void initDefaultUsers() {
        UserAccount[] defaultUsers = {
                UserAccount.builder().username("manager").password("123").role(1).build(),
                UserAccount.builder().username("manager2").password("1234").role(1).build(),
                UserAccount.builder().username("staff").password("12345").role(2).build(),
                UserAccount.builder().username("guest").password("123456").role(3).build()
        };

        for (UserAccount user : defaultUsers) {
            if (login(user.getUsername()).isEmpty()) {
                save(user);
                System.out.println("[INIT] Created default user: " + user.getUsername() + " (role=" + user.getRole() + ")");
            }
        }
    }
}
