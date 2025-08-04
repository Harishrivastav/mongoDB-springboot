package com.api.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class service{
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(String id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(String id, User userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setName(userDetails.getName());
            user.setMobile(userDetails.getMobile());
            user.setEmail(userDetails.getEmail());
            user.setHighestEducation(userDetails.getHighestEducation());
            user.setPhotoPath(userDetails.getPhotoPath());
            user.setResumePath(userDetails.getResumePath());
            return userRepository.save(user);
        }).orElseGet(() -> {
            userDetails.setId(id);
            return userRepository.save(userDetails);
        });
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}
