package ACSL;

import java.util.*;
import java.io.*;

public class numeral_triangle_senior {
    public static void main(String[] args) {
        String input = "A 9 5";
        Scanner in = new Scanner(input);

        String start = in.next();
        String delta = in.next();
        int rows = in.nextInt();

        int numelements = 0;
        for(int i = 1; i <= rows; i++){
            numelements = numelements +i;
        }
        String[] elements = new String[numelements];
        elements[0] = start;
        for(int i = 1; i < numelements; i++){
            elements[i] = hex_sum(start, delta);
            start = elements[i];
        }
        int back = numelements-1;
        String sum = "0";
        for(int i = 0; i < rows; i++){
            sum = hex_sum(sum, elements[back]);
            back = back -1;
        }

        while(sum.length()!=1){
            String tsum = "0";
            for(int i = 0; i < sum.length(); i++){
                String str = String.valueOf(sum.charAt(i));
                tsum = hex_sum(tsum, str);
            }
            sum = tsum;
        }
        System.out.println(sum);
    }

    public static String hex_sum(String str1, String str2){
        int sum = Integer.parseInt(str1, 16) + Integer.parseInt(str2, 16);

        String resultHex = Integer.toHexString(sum).toUpperCase();
        return resultHex;
    }

}
