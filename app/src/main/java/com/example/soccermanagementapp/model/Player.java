package com.example.soccermanagementapp.model;

public class Player implements SoccerEntity {
    private String name;
    private int age;
    private String nationality;
    private String position;
    private String club;
    private int number;

    public Player(String name, int age, String nationality, String position, String club, int number) {
        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.position = position;
        this.club = club;
        this.number = number;
    }

    @Override
    public String getDisplayName() {
        return name;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNationality() {
        return nationality;
    }

    public String getPosition() {
        return position;
    }

    public String getClub() {
        return club;
    }

    public int getNumber() {
        return number;
    }
}