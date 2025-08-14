package org.example;
import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        MinMaxValue numb = new MinMaxValue();
        if (numb.checkPath()) {
            numb.readFile();
            numb.findMinMax();
            numb.writeFile();
        }
    }
}

class MinMaxValue{
    private String path_;
    private double min_, max_;
    private int n_;
    private  double[] array_;
    private String[] str_array_;

    public MinMaxValue(){
        path_ = "";
        min_ = 0;
        max_ = 0;
        n_ = 0;
        array_ = null;
        str_array_ = null;
    }

    public boolean checkPath(){
        boolean flag = false;
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the path to the file: ");
        try{
            path_ = in.nextLine();
            File file = new File(path_);
            if (path_.trim().isEmpty() || !file.exists()) throw new IllegalArgumentException("Input error. File doesn't exist.");
            else flag = true;
        } catch (IllegalArgumentException e) {
            System.out.print(e.getMessage());
        }
        return flag;
    }
    public void writeFile(){
        try(FileWriter file = new FileWriter("result.txt", false)){
            file.write("Saving min and max values in file\n");
            file.write(Double.toString(min_));
            file.write(" ");
            file.write(Double.toString(max_));
        }catch (Exception e){
            System.out.print("File not write");
        }
    }

    public void readFile(){
        try (BufferedReader buf_read = new BufferedReader(new FileReader(path_))){
            int lineCount = 0;
            String line;
            while ((line = buf_read.readLine()) != null){
                if(lineCount == 0){
                    n_ = Integer.parseInt(line.trim());
                } else if(lineCount == 1){
                    String tmp = line.trim();
                    str_array_ = tmp.split(" ");
                }
                ++lineCount;
            }
        }catch (IOException e) {
            System.err.println("Not enter path file " + e.getMessage());
        }
    }

    private boolean parserLine(){
        boolean flag = false;
        array_ = new double[n_];
        int i = 0;
        int j = 0;
        if (n_ > str_array_.length)
            flag = true;
        while ((i < n_) && (!flag)) {
            if (j >= str_array_.length)
                flag = true;
            if (str_array_[j].matches("^[^0-9]+$")) {
                ++j;
            } else {
                array_[i] = Double.parseDouble(str_array_[j]);
                ++i;
                ++j;
            }
        }
        return flag;
    }

    public void findMinMax(){
        try {
            if (n_ <= 0)
                throw new IllegalArgumentException("Input error. Size <= 0");
            if (str_array_ == null) throw new IllegalArgumentException("Input error. Insufficient number of elements");
            if(parserLine())
                throw new IllegalArgumentException("Input error. Insufficient number of elements");
            double tmp_min = array_[0];
            double tmp_max = array_[0];
            for (int i = 0; i < array_.length; ++i) {
                if (tmp_min > array_[i]) {
                    tmp_min = array_[i];
                }
                if (tmp_max < array_[i]) {
                    tmp_max = array_[i];
                }
            }
            min_ = tmp_min;
            max_ = tmp_max;
            printMessage();
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    public void printMessage(){
        System.out.println(n_);
        for(int i = 0; i < array_.length; ++i){
            System.out.printf("%.1f ", array_[i]);
        }
        System.out.print("\n");
    }
}
