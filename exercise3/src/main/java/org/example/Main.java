package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num = scanNumber();
        int res = fibonachi(num);
        if ( res != -1)
            System.out.println(res);
    }

    static  public  int fibonachi(int n){
        if (n == 0) return 0;
        if (n == 1) return 1;
        try {
            if(n > 46) {
                throw new StackOverflowError("Too large n");
            }
        return fibonachi(n - 2) + fibonachi(n - 1);
        } catch (StackOverflowError e) {
            System.out.print(e.getMessage());
            return -1;
        }
    }

     static public int scanNumber(){
        String line;
        int res = 0;
        boolean flag = false;
        Scanner in = new Scanner(System.in);
        while (!flag){
            System.out.print("Please enter is number fibonacho: ");
            line = in.nextLine();
            try{
                res = Integer.parseInt(line);
                if (res < 0){
                    System.out.println("Number <= 0. Please, try again");
                    continue;
                }
                flag = true;
            }
            catch (NumberFormatException e){
                System.out.println("Could not parse a number. Please, try again");
            }
        }
        return res;
    }
}