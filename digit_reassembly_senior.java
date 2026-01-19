package ACSL;

import java.util.*;
import java.io.*;

public class digit_reassembly_senior {
    public static void main(String[] args) {
        String input = "13256709 3";
        Scanner in = new Scanner(input);
        int ans = 0;
        String num = in.next();
        int n = in.nextInt();
        int tlen = num.length();
        tlen = tlen + n - tlen%3;

        int[] aNum = new int[tlen];
        for (int i = 0; i < num.length(); i++)
        {
            aNum[i] = num.charAt(i) - '0';
        }
        int l = tlen/n;
        int c = 0;
        for(int i = 0; i < l; i++){

            int[] hold = new int[n];
            for(int j = 0; j < n; j++){
                hold[j] =aNum[c];
                c+=1;
            }
            ans = ans + arrayToInt(hold);
        }
        System.out.println(ans);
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
