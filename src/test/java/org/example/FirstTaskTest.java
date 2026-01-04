package org.example;

import net.datafaker.Faker;

import java.util.HashMap;
import java.util.Map;

public class FirstTaskTest {

    private String name;
    private int age;
    private String grade;


    Faker faker = new Faker();


    public void testCarInfo() {

        String carInfo = faker.brand().car();
        int carInfo1 = faker.number().numberBetween(2000, 2024);
        String carInfo3 = faker.vehicle().model();

        System.out.println("printInfo:" + carInfo + carInfo1 + carInfo3);
    }

    public void testUser() {
        String name = faker.name().firstName();
        String nameEmail = faker.internet().emailAddress();

        System.out.println("name:" + name);
        System.out.println("name and  email:" + nameEmail + name);
    }

    public void testStudent() {
        this.name = faker.name().fullName();
        this.age = faker.number().numberBetween(1, 100);
        this.grade = faker.options().option("A", "B", "C", "D", "F" );
        System.out.println("name:" + name);
        System.out.println("age:" + age);
        System.out.println("grade:" + grade);

    }
}