package ACSL;

import java.util.*;

public class tree_creation {
    public static void main(String[] args) {
        String input = "PYTHONN";
        int l = input.length();
        ArrayList<Character> ch = new ArrayList<Character>();
        ArrayList<Integer> values = new ArrayList<Integer>();
        ch.add(input.charAt(0));
        values.add(0);
        for (int i = 1; i < input.length(); i++) {
            char t = input.charAt(i);
            int aindex = 0;
            if(t>ch.get(0)){
                for(int j = 0; j < ch.size(); j++){
                    if(t>ch.get(j)){
                        aindex = aindex+1;
                    }
                }
                if(aindex == ch.size()){
                    ch.add(t);
                    values.add(0);
                } else {
                    ch.add(aindex, t);
                    values.add(aindex, 0);
                }
            } else {

                ch.add(aindex, t);
                values.add(aindex, 0);
            }
            //need to do values
            if(aindex==0){
                int h = values.get(aindex+1);
                h = h+1;
                values.set(aindex, h);
            } else if(aindex+1==ch.size()){
                int h = values.get(aindex-1);
                h = h+1;
                values.set(aindex, h);
            } else {
                int h2 = values.get(aindex-1);
                int h1 = values.get(aindex+1);
                int h = Math.max(h1, h2);
                h = h+1;
                values.set(aindex, h);
            }
        }

        //make two strings

        String first = "";
        String second = "";

        for(int i = 0; i < ch.size(); i++){
            char c = ch.get(i);
            int target = values.get(i)+1;
            boolean one = false;
            boolean two = false;
            for(int j = i; j < values.size(); j++){
                if(values.get(j) < target-1){
                    break;
                }
                if(values.get(j)==target){
                    two = true;
                }
            }
            for(int j = i; j>= 0; j--){
                if(values.get(j) < target-1){
                    break;
                }
                if(values.get(j)==target){
                    one = true;
                }
            }
            if(one == true && two == true){

            } else if(one == true){
                first = first + c;
            } else if(two==true){
                second = second +c;
            }
        }
        if(second.equals("")&&first.equals("")){
            System.out.println("NONE + NONE");
        } else if(second.equals("")){
            System.out.println(first + " NONE");
        } else if(first.equals("")){
            System.out.println("NONE " + second);
        } else {
            System.out.println(first + " " + second);
        }
    }
}
