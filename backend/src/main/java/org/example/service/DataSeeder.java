package org.example.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final UserService users;

    public DataSeeder(UserService users) { this.users = users; }

    @Override
    public void run(String... args) {
        users.ensureUser("Store Manager", "manager@imsportal.rw", "Manager@123", "manager");
        users.ensureUser("Aline Uwase", "aline@imsportal.rw", "Employee@123", "employee");
        users.ensureUser("Eric Mugisha", "eric@imsportal.rw", "Employee@123", "employee");
    }
}
