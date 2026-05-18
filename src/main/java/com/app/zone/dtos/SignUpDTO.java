package com.app.zone.dtos;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class SignUpDTO {

    private String name;
    private String email;
    private String password;
    private String phone;

}
