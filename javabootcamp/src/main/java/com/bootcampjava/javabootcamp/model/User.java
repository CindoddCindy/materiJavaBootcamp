package com.bootcampjava.javabootcamp.model;

public class User {

  public String name;
  String password;
  String address;
  public int phone;
  public boolean login;

  //konsturktor
  public User(String name, String phone, String address) {
  }
//konstruktor
  public User() {

  }

  public void setName(String name) {
    this.name = name;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  public int getPhone() {
    return phone;
  }

  public void setPhone(int phone) {
    this.phone = phone;
  }

  public User(String name, int phone, String address) {
    this.name = name;
    this.phone = phone;
    this.address = address;
  }

  @Override
  public String toString() {
    return "User{name='" + name + "', phone='" + phone + "', address='" + address + "'}";
  }


  public boolean setLogin( String  nama, String password ){
    boolean taniaLogin = true;
    String username = "Tania";
    String userPassword = "123";

    if (username == nama && userPassword == password){
      System.out.printf("user login : " + taniaLogin);
    }
    else {
      taniaLogin = false;
    }

     return  taniaLogin;
  }

  public Integer penjumlahan (int angka1, int angka2){
    int penjumlahan = angka1 + angka2;
    return  penjumlahan;
  }
  public String getName(){
    name ="George";
    return  name;
  }

  public String setUsername(String name){
   return name;
  }



}
