package com.example.Application.Services;

import com.example.Application.Repo.AppRepo;
import com.example.Application.Repo.UserRepo;
import com.example.Application.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class UserService {
    @Autowired
    private UserRepo userrepo;

    public User create (User user){
        return userrepo.save(user);
    }

    public User getId (Long id){
        return userrepo.findById(id).orElseThrow(()->new RuntimeException("Component Not Found"));
    }
    
}
