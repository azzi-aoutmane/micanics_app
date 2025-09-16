package com.garagists.garagisto.database.entities;


import jakarta.persistence.Entity;

@Entity
public class Car {
    String name;
    String marque;
    String model;
    int year;

}
