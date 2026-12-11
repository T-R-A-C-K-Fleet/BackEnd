package org.track.user.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.user.entity.User;
import org.track.user.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class UserService {

    @Inject
    UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.listAll();
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findByIdOptional(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional
    public User createUser(User user) {
        userRepository.persist(user);
        return user;
    }

    @Transactional
    public User updateUser(User user) {
        return userRepository.getEntityManager().merge(user);
    }

    @Transactional
    public boolean deleteUser(Integer id) {
        return userRepository.deleteById(id);
    }

}
