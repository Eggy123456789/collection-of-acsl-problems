package ACSL;

import java.util.*;
import java.io.*;

public class fibclock_senior {
    static int HH = 0;
    static int MM = 0;
    static int SS = 0;
    public static void main(String[] args) {
        String input = "RWGBG";
        Scanner in = new Scanner(input);

        char[] letters = in.next().toCharArray();
        int[] scale = {1, 1, 2, 3, 5};

        for(int i = 0; i < letters.length; i++){
            add(letters[i], scale[i]);
        }

        MM = MM*5;
        SS = SS*5;

        if(SS >=60){
            MM = MM + (SS/60);
            SS = SS % 60;
        }
        if(MM >=60){
            HH = HH + (MM/60);
            MM = MM % 60;
        }
        HH = HH % 12;

        System.out.print(String.format("%02d", HH));
        System.out.print(":");
        System.out.print(String.format("%02d", MM));
        System.out.print(":");
        System.out.print(String.format("%02d", SS));
    }

    public static void add(char c, int s){
        if(c=='R'){
            HH = HH +s;
        } else if(c=='G'){
            MM = MM +s;
        } else if(c=='B'){
            SS = SS + s;
        } else if(c == 'Y'){
            HH = HH +s;
            MM = MM +s;
        } else if(c == 'M'){
            HH = HH +s;
            SS = SS + s;
        } else if(c =='C'){
            SS = SS + s;
            MM = MM +s;
        }
    }


}
