package ACSL;

import java.util.*;
import java.io.*;

public class nextbase_freq_senior {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


            int n = in.nextInt(); //# of integers to generate
            int b = in.nextInt(); //new base
            long s = Long.parseLong(in.next(), b); //starting value

            int[] freq = new int[128];
            for(int j=0; j<n; j++) {
                String str = Long.toString(s, b);
                System.out.println(str);
                for(int p=0; p<str.length(); p++) {
                    freq[str.charAt(p)]++;
                }
                s++;
            }

            int mf = 0;
            for(int d=0; d<128; d++) {
                mf = Math.max(mf, freq[d]);
            }
            System.out.println(mf);

        in.close();
    }
}
