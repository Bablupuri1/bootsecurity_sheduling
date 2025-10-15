package com.bablu.UserServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bablu.GlobalExceptioHandling.InvalidAgeException;
import com.bablu.GlobalExceptioHandling.InvalideNameException;
import com.bablu.Model.User;
import com.bablu.Repo.UserRepo;

@Service
public class UserServiceIMPL implements UserServiceCommon {

    @Autowired
    private UserRepo userRepo;
    
    
    
    @Override
    public User insertRecord(User user) 
    {
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new InvalideNameException("Name cannot be empty!");
        }
        if (user.getAge() <= 0) {
            throw new InvalidAgeException("Age must be greater than 0! and must be positive only");
        }

        // ye saved user return karega jisme id bhi set hoga
        return userRepo.save(user);
    }

}
