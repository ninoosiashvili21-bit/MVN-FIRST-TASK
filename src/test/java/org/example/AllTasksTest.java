package org.example;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;
public class AllTasksTest {

        Faker faker = new Faker();

        // 1) Car
        @Test
        void task1_car() {
            String brand = faker.vehicle().make();
            String model = faker.vehicle().model();
            int year = faker.number().numberBetween(1990, 2024);

            System.out.println("CAR -> " + brand + " " + model + " " + year);
        }

        //  2) User + Constructor Overloading
        @Test
        void task2_user() {
            String name = faker.name().fullName();
            String email = faker.internet().emailAddress();

            System.out.println("USER1 -> " + name);
            System.out.println("USER2 -> " + name + " / " + email);
        }

        //  3) Student + getter/setter
        @Test
        void task3_student() {
            String name = faker.name().firstName();
            int age = faker.number().numberBetween(18, 30);
            double grade = faker.number().randomDouble(2, 1, 4);

            System.out.println("STUDENT -> " + name + ", age=" + age + ", grade=" + grade);
        }

        //  4) Calculator + overloading
        @Test
        void task4_calculator() {
            int a = faker.number().numberBetween(1, 5);
            int b = faker.number().numberBetween(1, 5);
            int c = faker.number().numberBetween(1, 5);

            System.out.println("MULTIPLY 2 -> " + (a * b));
            System.out.println("MULTIPLY 3 -> " + (a * b * c));
        }

        //  5) Book + toString
        @Test
        void task5_book() {
            String title = faker.book().title();
            String author = faker.book().author();
            int pages = faker.number().numberBetween(100, 500);

            System.out.println("BOOK -> " + title + " by " + author + " (" + pages + " pages)");
        }

        //  6) BankAccount
        @Test
        void task6_bankAccount() {
            int balance = faker.number().numberBetween(100, 1000);
            int withdraw = faker.number().numberBetween(50, 200);

            System.out.println("BALANCE BEFORE -> " + balance);

            if (balance - withdraw >= 100) {
                balance -= withdraw;
                System.out.println("WITHDRAW -> " + withdraw);
            } else {
                System.out.println("WITHDRAW DENIED (balance < 100)");
            }

            System.out.println("BALANCE AFTER -> " + balance);
        }

        //  7) Product + discount
        @Test
        void task7_product() {
            double price = faker.number().numberBetween(100, 500);
            double discount = faker.number().numberBetween(5, 30);

            double finalPrice = price - (price * discount / 100);

            System.out.println("PRODUCT -> price=" + price +
                    ", discount=" + discount + "%, final=" + finalPrice);
        }

        //  8) Address + User
        @Test
        void task8_address() {
            String city = faker.address().city();
            String street = faker.address().streetName();

            String userName = faker.name().fullName();

            System.out.println("USER -> " + userName);
            System.out.println("ADDRESS -> " + city + ", " + street);
        }

        //  9) Student.equals()
        @Test
        void task9_equals() {
            String studentId = faker.idNumber().valid();

            String id1 = studentId;
            String id2 = studentId;

            System.out.println("ID1 = " + id1);
            System.out.println("ID2 = " + id2);
            System.out.println("STUDENT ID MATCH -> " + id1);
        }
    }


