package org.example;
import user.User;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        findingNamesOfAdultUsers();
    }
        static void findingNamesOfAdultUsers () {
            Scanner in = new Scanner(System.in);
            System.out.print("Enter number: ");
            String line, line_age;
            int age, i = 0, num;
            boolean flag = true;
            ArrayList<User> student = null;
            while (flag) {
                line = in.nextLine();
                try {
                    num = Integer.parseInt(line);
                    if (num <= 0) {
                        System.out.print("Incorrect input. Number <=0. Please enter number: ");
                        continue;
                    }
                    student = new ArrayList<>(num);
                    for (; i < num; ++i) {
                        System.out.print("Enter name: ");
                        line = in.nextLine();
                        System.out.print("Enter age: ");

                        line_age = in.nextLine();
                        try {
                            age = Integer.parseInt(line_age);
                            if (age <= 0) {
                                System.out.println("Incorrect input. Age <= 0");
                                --i;
                                continue;
                            }
                            student.add(new User(line, age));
                        } catch (NumberFormatException e) {
                            System.out.println("Incorrect input. Age <= 0");
                        }

                    }
                    flag = false;
                } catch (NumberFormatException e) {
                    System.out.print("Could not parse a number. Please, try again ");
                }
            }
            printArrayList(student);
         }

    static void printArrayList(ArrayList<User> student){
        String result = student.stream()
                            .filter(age_stud -> age_stud.getAge() >= 18)
                            .map(User::getName)
                            .collect(Collectors.joining(", "));
        System.out.print(result);
    }
}