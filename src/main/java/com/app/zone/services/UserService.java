package com.app.zone.services;

import com.app.zone.dtos.LoginDTO;
import com.app.zone.dtos.SignUpDTO;
import com.app.zone.models.User;
import com.app.zone.repositories.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    public String Signup(SignUpDTO dto){
       if (userRepo.findByEmail(dto.getEmail()).isPresent()){
           return "user with email" + dto.getEmail();
       };

       User user = new User();
       user.setName(dto.getName());
       user.setEmail(dto.getEmail());
       user.setPhone(dto.getPhone());
       user.setPassword(dto.getPassword());

       userRepo.save(user);
       return "user created successully";

    }

    public String Login(LoginDTO dto){

        User user =userRepo.findByEmail(dto.getEmail())
                .orElse(null);

        if(user == null){
            return "User not found";
        }

        if(!user.getPassword().equals(dto.getPassword())){
            return "invalid password";
        }

        return "User Login Successfully";
    }
}
