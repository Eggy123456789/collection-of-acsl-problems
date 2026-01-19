package ACSL;

import java.util.*;
import java.io.*;

public class number_transformation_senior {
    public static void main(String[] args) {
        String input = "102438 3";
        Scanner in = new Scanner(input);
        String n = in.next();
        int nAsInt = Integer.parseInt(n);
        int p = in.nextInt();
        p= n.length() - p;

        int[] nArray = new int[n.length()];
        for (int i = 0; i < n.length(); i++) {
            nArray[i] = n.charAt(i) - '0';
        }
        int t = nArray[p];
        for(int i = 0; i < n.length(); i++){
            if(i < p){
                nArray[i] = nArray[i] +t;
            } else if(i==p){
                nArray[i] = primeFactors(nAsInt);
            } else {
                nArray[i] = Math.abs(nArray[i] - t);
            }
        }
        System.out.println(arrayToInt(nArray));
    }
    public static int primeFactors(int n) {
        int count = 0;
        boolean val = false;

        while (n % 2 == 0) {
            val = true;
            n = n / 2;
        }

        if (val) {
            count++;
        }
        for (int i = 3; i <= Math.sqrt(n); i = i + 2) {
            val = false;

            while (n % i == 0) {
                val = true;
                n = n / i;
            }
            if (val) {
                count++;
            }
        }
        if (n > 2) {
            count++;
        }

        return count;
    }
    public static int arrayToInt(int[] arr) {
        StringBuilder s = new StringBuilder();

        for (int i : arr)
        {
            s.append(i);
        }
        return Integer.parseInt(s.toString());
    }
}
