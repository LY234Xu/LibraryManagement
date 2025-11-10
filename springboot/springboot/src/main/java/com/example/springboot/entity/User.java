package com.example.springboot.entity;

import lombok.Data;

@Data
public class User {
    private Integer id;
    private String name;
    private String username;
    private String sex;
    private String phone;
    private String address;
}
