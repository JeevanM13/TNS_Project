package com.user.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.user.repository.UserRepository;
import com.user.users.User;

/**
 * Service class: Contains all the business logic of the application.
 * This service handles adding, updating, fetching, and deleting items from the database.
 * The @Autowired annotation injects an instance of ItemRepository into ItemService.
 */

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /** 
     * Save an item to the database.
     * Uses JpaRepository’s predefined save() method.
     */
    public User save(User user) {
        return userRepository.save(user);
    }

    /**
     * Fetch an item from the database using its ID.
     */
    public User getUser(long id) {
        return userRepository.findById(id).orElse(null);
    }

    /**
     * Update an existing item’s details.
     */
    public User update(long id, User user) {
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser != null) {
            existingUser.setName(user.getName());
            existingUser.setPassword(user.getPassword());
            return userRepository.save(existingUser);
        }
        return null;
    }

    /**
     * Delete an item by its ID.
     */
    public String delete(long id) {
        userRepository.deleteById(id);
        return "Item deleted with ID = " + id;
    }

    /**
     * Retrieve a list of all items.
     */
    public List<User> getUserList() {
        return userRepository.findAll();
    }
}