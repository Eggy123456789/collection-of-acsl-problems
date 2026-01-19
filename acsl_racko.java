package ACSL;

import java.util.*;
import java.io.*;

public class acsl_racko {
    public static void main(String[] args) {
        String info = "9 70";
        String rack = "40 35 30 56 32 58 44 17 45";
        String pile = "31 37 10 28 21 62 7 64 16 12";

        System.out.println(playRackO(info, rack, pile));
    }

    public static String playRackO(String info, String rack, String pile) {
        Scanner in = new Scanner(info);
        int slots = in.nextInt();
        int tCards = in.nextInt();
        in.close();
        int[] aRack = conversion(rack);
        int[] aPile = conversion(pile);
        int[] sA = conversion(rack);
        int[] sB = conversion(rack);

        for(int i = 0; i < aPile.length; i++){
            int steps = getStepdowns(aRack);
            if(steps==0){
                //System.out.println("stepdown");
                return lazyOutput(aRack);
            }
            //System.out.println("Stepdowns: "+steps);
            System.out.println(lazyOutput(aRack));
            System.out.println("Card drawn: " + aPile[i]);
            int a = stratA(slots, tCards, aRack, aPile[i]);
            System.out.println("This is A: " + a);
            int b = stratB(slots, tCards, aRack, aPile[i]);
            System.out.println("This is B: " + b);
            if(a==-1 && b==-1){
                //ignore the card
            } else if(a==-1){
                sB[b] = aPile[i];
                int bCount = getStepdowns(sB);
                if(bCount <= steps) {
                    aRack[b] = aPile[i];
                }

            } else if(b==-1){
                sA[a] = aPile[i];
                int aCount = getStepdowns(sA);
                if(aCount <= steps) {
                    aRack[a] = aPile[i];
                }

            } else {//both gave valid outcomes, check which is better
                sA[a] = aPile[i];
                int aCount = getStepdowns(sA);

                sB[b] = aPile[i];
                int bCount = getStepdowns(sB);

                if(aCount<bCount && aCount<=steps){
                    aRack[a] = aPile[i];
                } else if(bCount<aCount && bCount<=steps){
                    aRack[b] = aPile[i];
                } else if(aCount==bCount && aCount<=steps){
                    aRack[a] = aPile[i];
                }
            }
            sA = aRack.clone();
            sB = aRack.clone();

        }


        return lazyOutput(aRack);
    }

    public static int stratA(int slots, int tCards, int[] aRack, int card){
        int interval = tCards/slots;
        if(tCards%slots==0){

        } else {
            interval = interval+1;
        }

        int c = -1;
        int ans = -1;
        for(int i = 1; i <= tCards; i++){
            if((i-1)%interval==0){
                c=c+1;
            }
            if(card==i){
                //System.out.println(c);
                //System.out.println(aRack[c]);
                int t = checkInterval(slots, tCards, aRack[c]);
                if(t==c){

                } else {
                    //System.out.println(t);

                    ans = c;
                    return ans;
                }
            }
        }
        return -1;
    }

    public static int stratB(int slots, int tCards, int[] aRack, int card){
        int index = 0;

        for(int i = 0; i < aRack.length-2; i++){
            if(checkOrder(aRack[i], aRack[i+1], aRack[i+2])==false){
                int t1 = aRack[i];
                int t2 = aRack[i+1];
                int t3 = aRack[i+2];
                if(checkOrder(card, t2, t3) == true){
                    return i;
                } else if(checkOrder(t1, card, t3)==true){
                    return (i+1);
                } else if (checkOrder(t1, t2, card)==true) {
                    return (i+2);
                }
            }
        }

        return -1;
    }

    public static int[] conversion(String str) {

        String[] splitArray = str.split(" ");
        int[] array = new int[splitArray.length];

        for (int i = 0; i < splitArray.length; i++) {
            array[i] = Integer.parseInt(splitArray[i]);
        }
        return array;
    }

    public static int getStepdowns(int[] arr){
        int c = 0;
        for(int i = 1; i < arr.length; i++){
            if(arr[i-1] > arr[i]){
                c = c+1;
            }
        }
        return c;
    }

    public static int checkInterval(int slots, int tCards, int num){

        int interval = tCards/slots;
        if(tCards%slots==0){

        } else {
            interval = interval+1;
        }

        int c = -1;
        int ans = -1;
        for(int i = 1; i <= tCards; i++){
            if((i-1)%interval==0){
                c=c+1;
            }
            if(num==i){
                ans = c;
                return ans;
            }
        }
        return -1;
    }

    public static boolean checkOrder(int f, int s, int t){
        if(f < s && s < t){
            return true;
        }
        return false;
    }

    public static String lazyOutput(int[] arr){
        String t = "";

        for(int i = 0; i < arr.length-1; i++) {

            t = t + String.valueOf(arr[i]) + " ";
        }
        t= t + String.valueOf(arr[arr.length-1]);
        return t;
    }
}
