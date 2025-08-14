package com.bootcampjava.javabootcamp.model;

import java.util.Arrays;
import java.util.List;

public class UserProfile {
  User user = new User();

  public List<User> userProfile(String name, String phone, String address) {
    User user = new User(name, phone, address); // constructor must exist
    return Arrays.asList(user);
  }


  //buat user 2 profile dengan menambhakan parameter email


  public User userLoginActivity(String name, String password){
    user.setLogin(name, password);
    return user;

  }

  //buat user logout activity



}
