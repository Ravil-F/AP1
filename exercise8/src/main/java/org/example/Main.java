package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ascendingOrderSequence();
    }

    static void ascendingOrderSequence(){
        Scanner in = new Scanner(System.in);
        String line;
        boolean flag = true, has_int = false;
        int prev = Integer.MIN_VALUE;;

        while (flag){
                System.out.print("Enter number: ");
                line = in.nextLine();
                try {
                    int tmp = Integer.parseInt(line);
                    has_int = true;
                    if (tmp > prev) {
                        prev = tmp;
                    } else {
                        System.out.printf("The sequence is not ordered from the ordinal number of the number %d", tmp);
                        flag = false;
                    }
                } catch (NumberFormatException e) {
                    if (has_int)
                        System.out.print("The sequence is ordered in ascending order");
                    else {
                        System.out.print("Input error");
                   }
                    flag = false;
                }
        }
        in.close();;
    }
}