package ACSL;

import java.util.*;
import java.io.*;

public class acsl_book {
    public static void main(String[] args) {
        String text = "There are 10 kinds of people in the world:  those who know binary and those who don't!  Make sure you learn binary.  Computers all use it.";
        String message = "Could you be the 0 kind or the 1 kind?";
        String ans = "";

        int cCount = 1;
        for(int i = 0; i < message.length(); i++){
            char target = message.charAt(i);
            if(Character.isLetterOrDigit(target)==true) {
                int iter = cCount;
                //System.out.println("so we in " + target);
                //System.out.println(iter);
                int[] data = getPos(target, iter, text);
                //System.out.println(Arrays.toString(data));
                ans = ans + data[0] +"."+ data[1] + "." + data[2] + " ";

                cCount = cCount+1;
            } else {
                if(target== ' '){
                    ans = ans + "_";
                    int t = ans.length()-2;
                    if(ans.charAt(t)==' ') {
                        ans = removeSpaceAt(ans, t);
                    }
                } else {
                    ans = ans + target;
                    int t = ans.length()-2;
                    if(ans.charAt(t)==' ') {
                        ans = removeSpaceAt(ans, t);
                    }
                }
            }
        }



        //System.out.println(ans);
    }


    public static int[] getPos(char target, int iter, String text){
        int[] data = new int[3];
        boolean found = false;
        int i = 0;
        int count = 1;

        int s = 1;
        int w = 1;
        int c = 1;

        while(found==false && i < text.length()){
            char ch = text.charAt(i);
            int next = i+1;
            i = i+1;


            if(target==ch){
                if(count == iter) {
                    found = true;
                    data[0] = s;
                    data[1] = w;
                    data[2] = c;
                } else {
                    count = count+1;
                    c=c+1;
                }
            } else {

                //change swc
                if(ch=='.' || ch == '!' || ch == '?'){
                    s=s+1;
                    w=0;
                    c=1;
                } else if(Character.isLetterOrDigit(ch)==false && Character.isLetterOrDigit(text.charAt(next))){
                    c=1;
                    w=w+1;
                } else {
                    c=c+1;
                }
            }

        }

        if(found==false){

            iter = iter/2;
            //System.out.println("recursion call " + iter);

            return getPos(target, iter, text);
        }

        return data;
    }

    public static String removeSpaceAt(String str, int index){
        String ans = "";
        String ch = "";
        ans = str.substring(0, index) + ch + str.substring(index + 1);

        return ans;
    }

}
