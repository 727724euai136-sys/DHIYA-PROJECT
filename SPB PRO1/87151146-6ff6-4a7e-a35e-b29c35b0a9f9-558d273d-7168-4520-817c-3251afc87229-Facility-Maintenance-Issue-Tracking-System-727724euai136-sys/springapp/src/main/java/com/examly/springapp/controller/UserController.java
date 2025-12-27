// package com.examly.springapp.controller;

// import com.examly.springapp.model.User;
// import com.examly.springapp.service.UserService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;
// import java.util.List;

// @RestController
// @RequestMapping("/api/users")
// public class UserController {

//     @Autowired
//     private UserService userService;

//     @PostMapping
//     public User addUser(@RequestBody User user) {
//         return userService.addUser(user);
//     }

//     @GetMapping
//     public List<User> getAllUsers() {
//         return userService.getAllUsers();
//     }

//     @GetMapping("/{id}")
//     public User getUserById(@PathVariable int id) {
//         return userService.getUserById(id);
//     }

//     @PutMapping("/{id}")
//     public User updateUser(@PathVariable int id, @RequestBody User user) {
//         return userService.updateUser(id, user);
//     }

//     @GetMapping("/role/{role}")
//     public List<User> getUsersByRole(@PathVariable String role) {
//         return userService.getUsersByRole(role);
//     }

//     @GetMapping("/email/{email}")
//     public User getUserByEmail(@PathVariable String email) {
//         return userService.getUserByEmail(email);
//     }
// }


// package com.examly.springapp.controller;

// import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.bind.annotation.RequestMapping;

// @RestController  // <-- Must be present
// @RequestMapping("/api/users")
// public class UserController {
//     // controller methods
// }



package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User savedUser = userService.addUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @GetMapping("/page/{page}/{size}")
    public Page<User> getUsersWithPagination(@PathVariable int page, @PathVariable int size) {
        return userService.getUsersWithPagination(page, size);
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
        List<User> users = userService.getUsersByRole(role);
        if (users.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No users found with role: " + role);
        }
        return ResponseEntity.ok(users);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with email: " + email);
        }
        return ResponseEntity.ok(user);
    }
}
