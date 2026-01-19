package ACSL;
import java.math.BigInteger;
import java.util.*;
import java.io.*;
/*
Prompt: Given a number less than 1050 and a length n, find the sum of all the n-digit numbers
(starting on the left) that are formed such that, after the first n-digit number is formed all others are
formed by deleting the leading digit and taking the next n-digits.
 */
public class digit_reassembly {
    public static void main (String[] args) {

        BigInteger ans = BigInteger.valueOf(0);
        String input = "623387770165388734 11";

        Scanner in = new Scanner(input);
        String sNum = in.next();
        int digits = in.nextInt();


        String temp = sNum;
        long[] sDigits = new long[temp.length()];
        for (int i = 0; i < temp.length(); i++) {
            sDigits[i] = temp.charAt(i) - '0';
        }

        int start = 0;
        int end = digits;
        while(end<= sDigits.length){
            long[] tArray = Arrays.copyOfRange(sDigits, start, end);
            long add = ArraytoNum(tArray);
            BigInteger bAdd = BigInteger.valueOf(add);
            ans = ans.add(bAdd);
            start++;
            end++;
        }
        System.out.println(ans);
    }

    static long ArraytoNum(long[] x){
        long ans=0;
        for(int i=0;i<x.length;i++) {
            ans=ans*10+x[i];
        }
        return ans;
    }
}
