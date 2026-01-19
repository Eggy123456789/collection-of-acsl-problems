package ACSL;
import java.util.*;
import java.io.*;

public class diff {
    public static void main(String [] args){
        String input = "seashells seashore newjersey jerseyshore javaprogramming programinjava hurricanesandy hurrytosandbeaches antidisestablishmentarianism antitotalitarianism";
        Scanner in = new Scanner(input);
        String [] left = new String[5];
        String [] right = new String[5];
        for(int i = 0; i < 5; i++){
            left[i] = in.next();
            right[i] = in.next();
        }
        System.out.println(Arrays.toString(left));
        System.out.println(Arrays.toString(right));
        String c1 = "";
        String c2 = "";
        String c3 = "";
        String c4 = "";

        for(int i = 0; i < 5; i++){
            String output = "";
            c1 = findString1(left[i], right[i]);
            c2 = findString2(left[i], right[i]);
            c3 = findString3(left[i], right[i]);
            c4 = findString4(left[i], right[i]);
            for(int j = 0; j < c1.length(); j++){
                char t = c1.charAt(j);
                if(c2.contains("" + t) && c3.contains("" + t) &&c4.contains(""+t)&& !output.contains("" + t)){
                    output=output+t;
                }
            }
            char tempArray[] = output.toCharArray();

            // Sorting temp array using
            Arrays.sort(tempArray);
            if(tempArray.length==0){
                System.out.println("NONE");
            }else {
                System.out.println(tempArray);
            }
        }


    }


    public static String findString1(String a, String b){
        String out = "";
        String[] strSplit = a.split("");
        String[] osepw = b.split("");
        ArrayList<String> aList = new ArrayList<String>(Arrays.asList(strSplit));
        ArrayList<String> bList = new ArrayList<String>(Arrays.asList(osepw));
        //System.out.println(bList);
        for(int i = 0; i < aList.size(); i ++) {
            String t = aList.get(i);
            //System.out.println(t + "!");
            int index = bList.indexOf(t);
            if (index >= 0) {
                out = out +t;
                for (int j = index; j >= 0; j--) {
                    //System.out.println(bList.get(j));
                    bList.remove(j);
                }
                //System.out.println(bList);
            }
        }


        //System.out.println(out);
        return out;

    }

    public static String findString2(String a, String b){
        String out = "";
        String[] strSplit = a.split("");
        String[] osepw = b.split("");
        ArrayList<String> bList = new ArrayList<String>(Arrays.asList(strSplit));
        ArrayList<String> aList = new ArrayList<String>(Arrays.asList(osepw));
        //System.out.println(bList);
        for(int i = 0; i < aList.size(); i ++) {
            String t = aList.get(i);
            //System.out.println(t + "!");
            int index = bList.indexOf(t);
            if (index >= 0) {
                out = out +t;
                for (int j = index; j >= 0; j--) {
                    //System.out.println(bList.get(j));
                    bList.remove(j);
                }
                //System.out.println(bList);
            }
        }


        //System.out.println(out);
        return out;

    }

    public static String findString3(String a, String b){
        String out = "";
        String[] strSplit = a.split("");
        String[] osepw = b.split("");
        ArrayList<String> aList = new ArrayList<String>(Arrays.asList(strSplit));
        ArrayList<String> bList = new ArrayList<String>(Arrays.asList(osepw));
        Collections.reverse(aList);
        Collections.reverse(bList);
        //System.out.println(bList);
        for(int i = 0; i < aList.size(); i ++) {
            String t = aList.get(i);
            //System.out.println(t + "!");
            int index = bList.indexOf(t);
            if (index >= 0) {
                out = out +t;
                for (int j = index; j >= 0; j--) {
                    //System.out.println(bList.get(j));
                    bList.remove(j);
                }
                //System.out.println(bList);
            }
        }


        //System.out.println(out);
        return out;

    }

    public static String findString4(String a, String b){
        String out = "";
        String[] strSplit = a.split("");
        String[] osepw = b.split("");
        ArrayList<String> bList = new ArrayList<String>(Arrays.asList(strSplit));
        ArrayList<String> aList = new ArrayList<String>(Arrays.asList(osepw));
        Collections.reverse(aList);
        Collections.reverse(bList);
        //System.out.println(bList);
        for(int i = 0; i < aList.size(); i ++) {
            String t = aList.get(i);
            //System.out.println(t + "!");
            int index = bList.indexOf(t);
            if (index >= 0) {
                out = out +t;
                for (int j = index; j >= 0; j--) {
                    //System.out.println(bList.get(j));
                    bList.remove(j);
                }
                //System.out.println(bList);
            }
        }


        //System.out.println(out);
        return out;

    }
}
