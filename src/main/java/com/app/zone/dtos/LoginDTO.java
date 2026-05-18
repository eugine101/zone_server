package com.app.zone.dtos;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class LoginDTO {

    private String email;
    private String password;

}
