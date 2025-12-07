package org.patricia.pasakumi.service;

import java.util.Optional;

import org.patricia.pasakumi.model.User;

public class UserRepository {

    public boolean existsByUsername(String username) {
        throw new UnsupportedOperationException("Unimplemented method 'existsByUsername'");
    }

    public boolean existsByEmail(String email) {
        throw new UnsupportedOperationException("Unimplemented method 'existsByEmail'");
    }

    public void save(User user) {
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    public Optional<User> findByUsername(String username) {
        throw new UnsupportedOperationException("Unimplemented method 'findByUsername'");
    }

    public Optional<User> findByEmail(String email) {
        throw new UnsupportedOperationException("Unimplemented method 'findByEmail'");
    }

}
