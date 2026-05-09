package com.example.customerdetails.test;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OptionalTest1 {

    static class Employee{
        private String name;
        private int age;

        public Employee(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }

    public static void main(String[] args) {

        List<Employee> list=new ArrayList<>();
        for(int i=0;i<10;i++){
            list.add(new Employee("emp"+i,i+20));
        }

        Map<String, Employee> collect1 = list.stream().collect(Collectors.
                toMap(Employee::getName, u -> u, (u1, u2) -> u1));
        System.out.println(collect1);
        System.out.println(collect1.size());
    }

}
