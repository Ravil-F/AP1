package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MyTime time = new MyTime();
        time.scanTime();
        time.findTime();
        time.printTime();
    }
}

class MyTime {
    private int time_;
    private int hh_;
    private int mm_;
    private int ss_;
    private Scanner in_;

    //constructor
    public MyTime() {
        time_ = 0;
        hh_ = 0;
        mm_ = 0;
        ss_ = 0;
        in_ = new Scanner(System.in);
    }

    public void scanTime() {
        String line;
        boolean flag = false;
        while (!flag) {
            System.out.print("Please enter is time: ");
            line = in_.nextLine();
            try {
                time_ = Integer.parseInt(line);
                if (time_ < 0)
                    System.out.println("Incorrect time");
                flag = true;
            }catch (NumberFormatException e)
            {
                System.out.println("Could not parse a number. Please, try again");
            }
        }
    }

    public void findTime() {
        hh_ = time_ / 3600;
        mm_ = (time_ % 3600) / 60;
        ss_ = time_ % 60;
    }

    void printTime() {
        if (time_ >= 0)
            System.out.printf("%02d:%02d:%02d\n", hh_, mm_, ss_);
    }
}