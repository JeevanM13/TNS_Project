package com.user.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.user.service.UserService;
import com.user.users.User;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // POST → http://localhost:8086/items
    @PostMapping
    public User addUser(@RequestBody User user) {
        return userService.save(user);
    }

    // GET → http://localhost:8086/items/{id}
    @GetMapping("/{id}")
    public User getUser(@PathVariable long id) {
        return userService.getUser(id);
    }

    // PUT → http://localhost:8086/items/{id}
    @PutMapping("/{id}")
    public User updateUser(@PathVariable long id, @RequestBody User user) {
        return userService.update(id, user);
    }

    // DELETE → http://localhost:8086/items/{id}
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable long id) {
        return userService.delete(id);
    }

    // GET → http://localhost:8086/items
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getUserList();
    }
}