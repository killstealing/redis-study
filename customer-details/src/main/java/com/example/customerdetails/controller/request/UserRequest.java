package com.example.customerdetails.controller.request;


public class UserRequest {
    public UserRequest(String userName, int age) {
        this.userName = userName;
        this.age = age;
    }

    public UserRequest() {
    }

    private String userName;
    private int age;

    @Override
    public String toString() {
        return "UserRequest{" +
                "userName='" + userName + '\'' +
                ", age=" + age +
                '}';
    }
}
