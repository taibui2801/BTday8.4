package com.example.btday84.models;

public class User {
    private String uid;
    private String email;
    private String phone;
    private String name;
    private int age;
    private String gender;

    public User() {}

    public User(String uid, String email, String phone, String name, int age, String gender) {
        this.uid = uid;
        this.email = email;
        this.phone = phone;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
}