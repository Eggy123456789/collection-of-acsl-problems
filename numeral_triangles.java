package ACSL;

import java.util.*;
import java.io.*;
/*PROMPT: Construct a Numeral Octal Triangle according to the following rules. You will be given
        three positive integers: s, a starting number; d, a delta (the amount by which to increase each number in
        the triangle); and r the number of rows. The numbers s and d will be in octal.
        1. The first row contains the number s.
        2. Each of the next rows has one more number than the previous row.
        3. Each number in the triangle is d more than the previous number in the triangle.*/
public class numeral_triangles {
    public static void main (String[] args){


        String input = "4567 7 65 " +
                "3141 5 26 " +
                "765 43 21 " +
                "704 1776 " +
                "20 77 7 100";

        Scanner in = new Scanner(input);
        int [] line1 = new int [3];
        int [] line2 = new int [3];
        int [] line3 = new int [3];
        int [] line4 = new int [3];
        int [] line5 = new int [3];


        for(int j = 0; j < 3; j++){
            line1[j] = in.nextInt();
        }
        for(int j = 0; j < 3; j++){
            line2[j] = in.nextInt();
        }
        for(int j = 0; j < 3; j++){
            line3[j] = in.nextInt();
        }
        for(int j = 0; j < 3; j++){
            line4[j] = in.nextInt();
        }
        for(int j = 0; j < 3; j++){
            line5[j] = in.nextInt();
        }

        System.out.println(getDigitSum(line1));
        System.out.println(getDigitSum(line2));
        System.out.println(getDigitSum(line3));
        System.out.println(getDigitSum(line4));
        System.out.println(getDigitSum(line5));


    }
    static int getDigitSum(int[] inArray) {
            int ans = 0;
            int start = inArray[0];
            int delta = inArray[1];
            int rows = inArray[2];
            int numbers = (inArray[2]*(inArray[2]+1))/2;
            int[] numList = new int[numbers];
            numList[0] = start;
            for(int i = 1; i < numbers; i++){
                start = octal_sum(start, delta);

                numList[i] = start;
            }
            for (int i = numList.length - 1; i >= numList.length-rows; i--) {
                while (numList[i] > 0) {
                    ans = ans + numList[i] % 10;
                    numList[i] = numList[i] / 10;
                }
            }
            return ans;

    }
    static int octal_sum(int a,int b) {
        int sum=0, carry=0, d=0, m = 1;
        while(a!=0 || b!=0 || carry!=0) {
            d=0;
            d=carry+(a%10)+(b%10);
            a/=10;b/=10;
            if(d>7) {
                carry=1;
                d=d%8;
            } else {
                carry = 0;
            }
            sum += d*m;
            m *= 10;
        }
        return sum;     //returns octal sum of a and b
    }
}