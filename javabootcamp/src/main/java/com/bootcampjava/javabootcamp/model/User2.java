package com.bootcampjava.javabootcamp.model;

import org.apache.coyote.http11.filters.SavedRequestInputFilter;

public class User2 {
  public String name;
  public Integer angka;
  public Boolean login;

  public void setName(){

  }

  public String getName(){
    String name = "Adi";
    //Integer nomor = 1;
    return name;
  }

  public  Integer penjumlahan(int angka1, int angka2 ){
     Integer penambahan = angka1 + angka2;
     return penambahan;
  }
/*
  public String userName(){

  }

 */
}
