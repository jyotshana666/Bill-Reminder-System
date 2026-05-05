package com.test.bill.system.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.test.bill.system.Entity.UserEntity;
import com.test.bill.system.Repository.UserRepository;

@Service
public class UserService {
    private final UserRepository Repo;
    
    public UserService(UserRepository Repo) {
        this.Repo = Repo;
    } 

    public List<UserEntity> getAllUsers() {
        return Repo.findAll();
    }

    public UserEntity getUserById(Long id) {
        return Repo.findById(id).orElseThrow();
    }

    public UserEntity createUser(UserEntity user) {
        return Repo.save(user);
    }

    public UserEntity updateUser(Long id, UserEntity user) {
        UserEntity user1 = Repo.findById(id).orElseThrow();

        user1.setUser_name(user.getUser_name());
        user1.setUser_phone(user.getUser_phone());
        user1.setLocation(user.getLocation());
        return Repo.save(user1);

    }

    public void deleteUser(Long id) {
        Repo.deleteById(id);
    }   
}

