package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        numberSearchArray();
    }

    static void numberSearchArray(){
        int n = scanNumber();
        if (n <= 0) {
            System.out.print("Input error. Size <= 0");
        } else{
            int[] array = new int[n];
            scanArray(array);
            int[] res_array = new int[n];
            numberSearch(array, res_array);
            if(!cheakEmpty(res_array)) System.out.println("There are no such elements");
            else printResArray(res_array);
        }
    }

    static int scanNumber(){
        String line;
        int res = 0;
        boolean flag = false;
        Scanner in = new Scanner(System.in);
        while (!flag){
            System.out.print("Please enter is number: ");
            line = in.nextLine();
            try {
                res = Integer.parseInt(line);
                flag = true;
            }
            catch (NumberFormatException e){
                System.out.println("Could not parse a number. Please, try again");
            }
        }
        return res;
    }

    static void scanArray(int[] array){
        int i = 0;
        while (i < array.length){
            array[i] = scanNumber();
            ++i;
        }
    }

    static void printResArray(int[] array){
        int i = 0;
        while (i < array.length){
            if(array[i] > 0)
                System.out.printf("%d\n", array[i]);
            ++i;
        }
    }

    static void numberSearch(int[] array, int[] res_array){
        int i = 0, res_i = 0;
        int last_num;
        int first_num;
        while (i < array.length ){
            last_num = array[i] % 10;
            first_num = firstNumberInArray(array[i]);
            if(last_num == first_num) {
                res_array[res_i] = array[i];
                ++res_i;
            }
            ++i;
        }
    }

    static int  firstNumberInArray(int num){
        int first = num;
        while (first >= 10){
           first = first / 10;
        }
        return first;
    }

    static boolean cheakEmpty(int[] res_array){
        int i = 0;
        int count = 0;
        while (i < res_array.length){
            if(res_array[i] > 0){
                ++count;
            }
            ++i;
        }
        return count != 0;
    }
}