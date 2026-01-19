package ACSL;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class acsl_tiles_senior_2 {
    public static void main(String[] args) {
        int originalRows = 5923;
        String handTiles = "56 27 73 34 99 45 32 17 64 57 18 11";
        String drawPile = "36 92 22 50 82";

        int zeros = (int)(Math.log10(originalRows))+1;
        zeros = 4-zeros;
        String or = Integer.toString(originalRows);
        char[] lastNum = new char[4];
        for(int i = 0; i < zeros; i++){
            lastNum[i] = '0';
        }
        int i2 = 0;
        for(int i = zeros; i < 4; i++){
            lastNum[i] = or.charAt(i2);
            i2+=1;
        }
        ArrayList<String> hList = new ArrayList<>();
        ArrayList<String> dList = new ArrayList<>();
        Scanner in = new Scanner(handTiles);
        while(in.hasNext()){
            String a = in.next();
            a = multTen(a);
            hList.add(a);
        }
        in = new Scanner(drawPile);
        while(in.hasNext()){
            String a = in.next();
            a = multTen(a);
            dList.add(a);
        }
        //above is input stuff
        System.out.println(Arrays.toString(lastNum));
        boolean doublePlay = true;
        int rStart = 0;
        while(canPlay(lastNum, hList, dList) == true && hList.isEmpty()==false){
            int[] hOut = rowIndexCardHand(lastNum, hList, rStart);
            /*System.out.println("hOut default inputs");
            System.out.println(lastNum);
            System.out.println(hList);
            System.out.println(dList);
            System.out.println(rStart);*/
            System.out.println("hOut default" + Arrays.toString(hOut));

            if(hOut[0]!=-1){
                rStart = hOut[0] +1;
                if(rStart==4){
                    rStart=0;
                }
                System.out.println(rStart);
            }
            if(hOut[0]==-1){
                int[] dOut = rowIndexCardHand(lastNum, dList, rStart);
                System.out.println("dOut" + Arrays.toString(dOut));
                if(dOut[0]!=-1){
                    rStart = dOut[0] +1;
                    if(rStart==4){
                        rStart=0;
                    }
                    System.out.println(rStart);
                }
                if(dOut[0]==-1){
                    System.out.println("sum ting wong");
                } else {
                    for(int i = 0; i < dOut[1]; i++){
                        hList.add(dList.get(0));
                        dList.remove(0);
                    }
                    String str = String.valueOf(dOut[2]);
                    int hold = dOut[2];
                    int row = dOut[0];
                    dOut[2] = Integer.parseInt(str.substring(str.length() - 1));
                    lastNum[dOut[0]] = Character.forDigit(dOut[2], 10);
                    dList.remove(0);
                    while(checkSameDigits(hold)==true && hList.isEmpty()==false && doublePlay==true){ //make sure to update hold
                        int[] hOutDouble = rowIndexCardDouble(row, lastNum, hList);
                        System.out.println("houtdouble after draw" + Arrays.toString(hOutDouble));
                        if(hOutDouble[0]==-1){
                            int[] dOutDouble = rowIndexCardDouble(row, lastNum, dList);
                            System.out.println("doutdouble after draw" + Arrays.toString(dOutDouble));
                            if(dOutDouble[0]==-1){
                                doublePlay = false;
                                hold = 989;
                                int l = dList.size();
                                for(int i = 0; i < l; i++){
                                    String t = dList.get(0);
                                    hList.add(t);
                                    dList.remove(0);
                                }
                            } else {
                                for(int i = 0; i < dOutDouble[1]; i++){
                                    hList.add(dList.get(0));
                                    dList.remove(0);
                                }
                                String dStr = String.valueOf(dOutDouble[2]);
                                hold = dOutDouble[2];
                                dOutDouble[2] = Integer.parseInt(dStr.substring(dStr.length() - 1));
                                lastNum[dOutDouble[0]] = Character.forDigit(dOutDouble[2], 10);
                                dList.remove(0);
                            }
                        } else {
                            hold = hOutDouble[2];
                            String dStr = String.valueOf(hOutDouble[2]);
                            hOutDouble[2] = Integer.parseInt(dStr.substring(dStr.length() - 1));
                            lastNum[hOutDouble[0]] = Character.forDigit(hOutDouble[2], 10);
                            hList.remove(hOut[1]);
                            if(hList.isEmpty()==true){
                                break;
                            }
                        }
                    }
                }
            } else {
                String str = String.valueOf(hOut[2]);
                int hold = hOut[2];
                int row = hOut[0];
                hOut[2] = Integer.parseInt(str.substring(str.length() - 1));
                lastNum[hOut[0]] = Character.forDigit(hOut[2], 10);
                hList.remove(hOut[1]); //index
                if(hList.isEmpty()==true){
                    break;
                }
                while(checkSameDigits(hold)==true && hList.isEmpty()==false){ //make sure to update hold
                    int[] hOutDouble = rowIndexCardDouble(row, lastNum, hList);
                    System.out.println("houtdouble after hand" + Arrays.toString(hOutDouble));
                    System.out.println(hList);
                    if(hOutDouble[0]==-1){
                        int[] dOutDouble = rowIndexCardDouble(row, lastNum, dList);
                        System.out.println("doutdouble after hand" + Arrays.toString(dOutDouble));
                        if(dOutDouble[0]==-1){
                            doublePlay = false;
                            hold = 989;
                            int l = dList.size();
                            for(int i = 0; i < l; i++){
                                String t = dList.get(0);
                                hList.add(t);
                                dList.remove(0);
                            }
                        } else {
                            for(int i = 0; i < dOutDouble[1]; i++){
                                hList.add(dList.get(0));
                                dList.remove(0);
                            }
                            String dStr = String.valueOf(dOutDouble[2]);
                            hold = dOutDouble[2];
                            dOutDouble[2] = Integer.parseInt(dStr.substring(dStr.length() - 1));
                            lastNum[dOutDouble[0]] = Character.forDigit(dOutDouble[2], 10);
                            dList.remove(0);
                        }
                    } else {
                        hold = hOutDouble[2];
                        String dStr = String.valueOf(hOutDouble[2]);
                        hOutDouble[2] = Integer.parseInt(dStr.substring(dStr.length() - 1));
                        lastNum[hOutDouble[0]] = Character.forDigit(hOutDouble[2], 10);
                        hList.remove(hOut[1]);
                        if(hList.isEmpty()==true){
                            break;
                        }
                    }
                }
            }
            System.out.println(lastNum);
            System.out.println(hList);
            System.out.println(dList);
        }

        System.out.println(lastNum);
        System.out.println(hList);
        int ans = 0;
        System.out.println(dList);
        if(hList.isEmpty()==true){
            System.out.println(0);
        } else {
            for (int i = 0; i < hList.size(); i++) {
                String t = hList.get(i);
                for (int j = 0; j < t.length(); j++) {
                    int temp = Integer.parseInt(String.valueOf(t.charAt(j)));
                    ans = temp + ans;
                }
            }
            for (int i = 0; i < dList.size(); i++) {
                String t = dList.get(i);
                for (int j = 0; j < t.length(); j++) {
                    int temp = Integer.parseInt(String.valueOf(t.charAt(j)));
                    ans = temp + ans;
                }
            }

        }
        System.out.println(ans);
    }
    public static boolean canPlay(char[] lastNum, ArrayList<String> hList, ArrayList<String> dList){
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < hList.size(); j++){
                String t = hList.get(j);
                for(int k = 0; k < t.length(); k++){
                    if(t.charAt(k)==lastNum[i]){
                        return true;
                    }
                }
            }
        }
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < dList.size(); j++){
                String t = dList.get(j);
                for(int k = 0; k < t.length(); k++){
                    if(t.charAt(k)==lastNum[i]){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public static int[] rowIndexCardHand(char[] lastNum, ArrayList<String> hList, int rStart){ //can also be used for draw ig
        int[] ans = new int[3]; //first is the row, second is the index, third is value of the card
        for(int i = 0; i < hList.size(); i++){
            String t = hList.get(i);
            for(int j = rStart; j < 4; j++){
                for(int k = 0; k < t.length(); k++){
                    if(t.charAt(k)==lastNum[j]){
                        ans[0] = j;
                        ans[1] = i;
                        if(k==0){
                            ans[2] = Integer.parseInt(hList.get(i));
                        } else{
                            ans[2] = reverseStringToInt(hList.get(i));
                        }
                        return ans;
                    }
                }
            }
            for(int j = 0; j < rStart; j++){
                for(int k = 0; k < t.length(); k++){
                    if(t.charAt(k)==lastNum[j]){
                        ans[0] = j;
                        ans[1] = i;
                        if(k==0){
                            ans[2] = Integer.parseInt(hList.get(i));
                        } else{
                            ans[2] = reverseStringToInt(hList.get(i));
                        }
                        return ans;
                    }
                }
            }
        }

        ans[0] = -1;
        return ans;
    }
    public static int[] rowIndexCardDouble(int row, char[] lastNum, ArrayList<String> hList){
        int[] ans = new int[3];
        char hold = lastNum[row];
        for(int i = 0; i < hList.size(); i++){
            String t = hList.get(i);
            for(int k = 0; k < t.length(); k++){
                if(t.charAt(k)==hold){
                    ans[0] = row;
                    ans[1] = i;
                    if(k==0){
                        ans[2] = Integer.parseInt(hList.get(i));
                    } else{
                        ans[2] = reverseStringToInt(hList.get(i));
                    }
                    return ans;
                }
            }
        }

        ans[0] = -1;
        return ans;
    }
    public static boolean checkSameDigits(int N) {
        if((N > 9 && N < 100)==false){
            return false;
        }
        int digit = N % 10;

        while (N != 0) {
            int current_digit = N % 10;
            N = N / 10;
            if (current_digit != digit) {
                return false;
            }
        }
        return true;
    }

    public static int reverseStringToInt(String str){
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.reverse();
        return Integer.parseInt(String.valueOf(sb));
    }
    public static String multTen(String str){
        int a = Integer.parseInt(str);
        if(str.length()==1){
            a = a*10;
        }
        return String.valueOf(a);
    }

}
