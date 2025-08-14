package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n = scanNumber();
        if (n <= 0) {
            System.out.print("Input error. Size <= 0");
        } else{
            int[] array = new int[n];
            scanArray(array);
                if(chechNegativeNumber(array) > 0){
                    System.out.print(arithmeticMeanNegative(array));
                }
                else System.out.println("There are no negative elements");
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
        for(int i = 0; i < array.length; ++i){
            array[i] = scanNumber();
        }
    }

    static int chechNegativeNumber(int[] array){
        int flag = 0;
        for(int i = 0; i < array.length; ++i){
            if(array[i] < 0) ++flag;
        }
        return flag;
    }

    static int arithmeticMeanNegative(int[] array){
        int res = 0;
        int count = 0;
        for(int i = 0; i < array.length; ++i){
            if (array[i] < 0){
                res = res + array[i];
                ++count;
            }
        }
        res = res / count;
        return res;
    }
}