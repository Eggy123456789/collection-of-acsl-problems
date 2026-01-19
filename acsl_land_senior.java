package ACSL;

import java.util.*;
import java.io.*;

public class acsl_land_senior {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String cities = "ABCDEFGHJK";
        int[] dists = {450, 140, 125, 365, 250, 160, 380, 235, 320};

            int c1 = cities.indexOf(in.next().charAt(0));
            int c2 = cities.indexOf(in.next().charAt(0));

            double D = 0;  //total distance
            for(int j=c1; j<c2; j++)
                D += dists[j];

            String s1, s2;
            s1 = in.next();  //starting time of person 1
            s2 = in.next();
            int t1 = Integer.parseInt(s1.substring(0, s1.length()-1));
            if(s2.charAt(0)=='P' && t1!=12)
                t1 += 12;
            else if(s2.charAt(0)=='A' && t1==12)
                t1 = 0;

            s1 = in.next();  //starting time of person 2
            s2 = in.next();
            int t2 = Integer.parseInt(s1.substring(0, s1.length()-1));
            if(s2.charAt(0)=='P' && t2!=12)
                t2 += 12;
            else if(s2.charAt(0)=='A' && t2==12)
                t2 = 0;

            if(Math.abs(t2-t1)>12) {
                if(t1<t2)
                    t1 += 24;
                else
                    t2 += 24;
            }

            s1 = in.next(); //speed1
            s2 = in.next(); //speed2
            int v1 = Integer.parseInt(s1.substring(0, s1.length()-1));
            int v2 = Integer.parseInt(s2);

            double ans = 0;
            if(D==0)
                ;
            else if(t1 < t2)
                ans = (t2-t1) + Math.max(0,(D-(t2-t1)*v1)/(v1+v2));
            else  //t2 < t1
                ans = Math.max(0, (D-(t1-t2)*v2)/(v1+v2));

            System.out.println((int)ans + ":" +
                    String.format("%02d", (int)(ans%1*60 + 0.5)));


        in.close();
    }
}
//A, C, 1, PM, 2, PM, 50, 60