package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        start();
    }

    static void start() {
        double ax, ay, bx, by, cx, cy;
        ax = scanNumber();
        ay = scanNumber();
        bx = scanNumber();
        by = scanNumber();
        cx = scanNumber();
        cy = scanNumber();

        double a = calculateDist(ax, ay, bx, by);
        double b = calculateDist(bx, by, cx, cy);
        double c = calculateDist(ax, ay, cx, cy);
        if (!checkTriangle(a, b, c)){
            perimetrTriangle(a, b, c);
        }
    }

    static double calculateDist(double x1, double y1, double x2, double y2){
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
    static boolean checkTriangle(double a, double b, double c){
        boolean flag;
        double p = (a + b + c) / 2;
        double S = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        if (S == 0) {
            System.out.println("It's not a triangle");
            flag = true;
        } else flag = false;
        return  flag;
    }

    static void perimetrTriangle(double a, double b, double c){
        System.out.printf("Perimeter: %.3f", a + b + c);
    }

    static double scanNumber(){
        double tmp = 0.0;
        boolean flag = false;
        Scanner in = new Scanner(System.in);
        do{
            System.out.print("Please enter a number: ");
            String line = in.nextLine();
            try {
                tmp = Double.parseDouble(line);
                flag = true;
            } catch (NumberFormatException e) {
                System.out.println("Could not parse a number. Please, try again");
            }
        } while (!flag);
        return tmp;
    }
}