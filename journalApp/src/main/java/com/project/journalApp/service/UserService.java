package com.project.journalApp.service;

import com.project.journalApp.entity.User;
import com.project.journalApp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public List<User> getAll() {
        return userRepo.findAll();
    }

    public Optional<User> getById(ObjectId myId) {

        return userRepo.findById(myId);
    }

    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }
    public User saveNewUser(User user)
    {
        return userRepo.save(user);
    }

    public void removeUserById(ObjectId id) {
        userRepo.deleteById(id);
    }

    public User findByUserName(String username)
    {
       return  userRepo.findByUserName(username);
    }

    public List<User> saveAllUser(List<User> list) {
        return userRepo.insert(list);
    }
}
