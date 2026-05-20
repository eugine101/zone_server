package com.app.zone.services;

import com.app.zone.dtos.LoginDTO;
import com.app.zone.dtos.SignUpDTO;
import com.app.zone.models.User;
import com.app.zone.repositories.UserRepo;
import com.app.zone.util.jwt;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final jwt jt;
    public UserService(UserRepo userRepo,PasswordEncoder passwordEncoder,jwt jt){
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jt=jt;
    }

    public String Signup(SignUpDTO dto){
       if (userRepo.findByEmail(dto.getEmail()).isPresent()){
           return "user with email" + dto.getEmail();
       };

       User user = new User();
       user.setName(dto.getName());
       user.setEmail(dto.getEmail());
       user.setPhone(dto.getPhone());
       user.setPassword(passwordEncoder.encode(dto.getPassword()));


       userRepo.save(user);
       return "user created successully";

    }

    public String Login(LoginDTO dto){

        User user =userRepo.findByEmail(dto.getEmail())
                .orElse(null);

        if(user == null){
            return "User not found";
        }

       if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())){
            return "Wrong Credenctials";
        }

        return jt.generateToken(user.getEmail());
    }
}
