package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        startSelectionArraySort();
    }

    static void startSelectionArraySort(){
        int n = scanNumber();
        if (n <= 0) {
            System.out.print("Input error. Size <= 0");
        } else {
            double[] array = new double[n];
            scanArray(array);
            sortArraySelection(array);
            printArray(array);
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

    static void scanArray(double[] array){
        int i = 0;
        while (i < array.length){
            array[i] = scanDoubleArray();
            ++i;
        }
    }

    static double scanDoubleArray(){
        String line;
        double res = 0;
        boolean flag = false;
        Scanner in = new Scanner(System.in);
        while (!flag){
            System.out.print("Please enter is number: ");
            line = in.nextLine();
            try {
                res = Double.parseDouble(line);
                flag = true;
            }
            catch (NumberFormatException e){
                System.out.println("Could not parse a number. Please, try again");
            }
        }
        return res;
    }

    static void printArray(double[] array){
        int i = 0;
        while (i < array.length){
            System.out.printf("%f ", array[i]);
            ++i;
        }
        System.out.print("\n");
    }

    static void sortArraySelection(double[] array){
        double max;
        int ind = 0;
        for(int i = 0; i < array.length; ++i){
            max = array[0];
            ind = 0;
            for(int j = 1; j < array.length - i; ++j) {
                if (max < array[j]) {
                    max = array[j];
                    ind = j;
                }
            }
            double temp = array[array.length - i - 1];
            array[array.length - i - 1] = max;
            array[ind] = temp;
        }
    }
}