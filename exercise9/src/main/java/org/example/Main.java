package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        stringFiltering();
    }

    static void stringFiltering(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number: ");
        String text = in.nextLine();
        int ind = 0;
        try{
            ind = Integer.parseInt(text);
        }catch (NumberFormatException e){
            System.out.print("Input error");
        }

        ArrayList<String> line = new ArrayList<>(ind);
        ArrayList<String> res = new ArrayList<>();
        for(int i = 0; i < ind; ++i){
            System.out.print("Enter text: ");
            text = in.nextLine();
            line.add(text);
        }

        System.out.print("Enter filter: ");
        text = in.nextLine();

        findStrFilter(line, res, text);

        printArrayList(res);
    }

    static void findStrFilter(ArrayList<String> line, ArrayList<String> res, String text){
        for(String i : line){
            int presence = 0;
            int j = 0;
            for(int pres = 0; pres < text.length(); ++pres){
                for( ; j < i.length(); ++j){
                    if (i.charAt(j) == text.charAt(pres)) {
                        ++presence;
                        ++j;
                        break;
                    } else {
                        presence = 0;
                        pres = 0;
                    }
                }
            }
            if (presence == text.length()) res.add(i);
        }
    }

    static void printArrayList(ArrayList<String> line){
        for(String i : line){
            System.out.println(i);
        }
    }
}