package com.sugarcode.splitwisenov26.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class User extends BaseModel{
    private String name;
    private String email;
    private String password;
    private String phoneNumber;

    //NEw changes for the user new fields to be added 
}
