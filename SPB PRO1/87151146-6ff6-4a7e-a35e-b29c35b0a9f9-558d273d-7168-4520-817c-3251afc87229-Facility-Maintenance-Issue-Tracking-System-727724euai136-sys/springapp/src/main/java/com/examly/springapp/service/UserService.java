// package com.examly.springapp.service;

// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.UserRepo;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import java.util.List;

// @Service
// public class UserService {

//     @Autowired
//     private UserRepo userRepo;

//     public User addUser(User user) {
//         return userRepo.save(user);
//     }

//     public List<User> getAllUsers() {
//         return userRepo.findAll();
//     }

//     public User getUserById(int id) {
//         return userRepo.findById(id).orElse(null);
//     }

//     public User updateUser(int id, User user) {
//         user.setId(id);
//         return userRepo.save(user);
//     }

//     public List<User> getUsersByRole(String role) {
//         return userRepo.findByRole(role);
//     }

//     public User getUserByEmail(String email) {
//         return userRepo.findByEmail(email);
//     }
// }

package com.examly.springapp.service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public User addUser(User user) {
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User getUserById(int id) {
        return userRepo.findById(id).orElse(null);
    }

    public User updateUser(int id, User user) {
        user.setId(id);
        return userRepo.save(user);
    }

    public Page<User> getUsersWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepo.findAll(pageable);
    }

    public List<User> getUsersByRole(String role) {
        return userRepo.findByRole(role);
    }

    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email);
    }
}
