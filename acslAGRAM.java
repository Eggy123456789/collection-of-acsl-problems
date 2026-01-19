package ACSL;
import java.util.*;
/*
PROMPT:
The dealer deals five cards to each player. The opponent player leads any card, playing it face up
in the middle of the playing area.
For this program the following strategy will be used to determine which card the dealer will play:
The dealer must play a card of the same suit if he can.
He plays the lowest card in that suit that is of a higher rank than the card the opponent
played.
If he does not have such a card, he plays his lowest card in that suit.
If he does not have a card in that suit, he plays the lowest ranking card regardless of suit.
We guarantee there will be no ties.



 */
public class acslAGRAM {
    public static void main(String[] args){
        String input = "TC, KC, 5H, AD, 7C, TS";
        input = input.replace(",", " ");

        Scanner in = new Scanner(input);
        char oppN2 = in.next().charAt(0);
        int oppN = getCardValue(oppN2);
        char[] dNum2 = new char[5];

        for(int i = 0; i < 5; i++){
            dNum2[i] = in.next().charAt(0);
        }

        in.close();
        int[] dNum = new int[5];
        for(int i = 0; i < 5; i++){
            dNum[i] = getCardValue(dNum2[i]);
        }
        Scanner in2 = new Scanner(input);
        char oppS = in2.next().charAt(1);
        char[] dSuit = new char[5];
        for(int i = 0; i < 5; i++){
            dSuit[i] = in2.next().charAt(1);
        }
        //System.out.println(Arrays.toString(dNum2));
        //System.out.println(Arrays.toString(dNum));
        //System.out.println(Arrays.toString(dSuit));
       //System.out.println(oppS);

        int sindex = 0;
        boolean isSameSuit = false;
        for(int i = 0; i < 5; i++){
            if(oppS==dSuit[i]){
                isSameSuit= true;
            }
        }
        int aIndex = 0;
        int min = dNum[0];
        int big = 100000;
        boolean fail = true;
        int tmin = 10000000;
        //System.out.println(isSameSuit);
        if(isSameSuit==true){
            for(int i = 0; i <5; i++){
                if(oppS==dSuit[i]){

                    //System.out.println(dNum[i]);
                    if(oppN < dNum[i] && dNum[i] < big){
                        //System.out.println(dNum[i]);
                        aIndex = i;
                        big = dNum[i];

                        fail = false;
                    }
                }
            }
            //System.out.println(fail);
            if(fail==true) {
                for (int i = 0; i < 5; i++) {
                    //System.out.println(dSuit[i]);
                    if (oppS == dSuit[i] && tmin>dNum[i]) {
                        //System.out.println(dSuit[i]);
                        aIndex = i;
                        tmin = dNum[i];
                    }
                }
            }
            System.out.print(dNum2[aIndex]);
            System.out.print(dSuit[aIndex]);

        } else {
            //System.out.println("hi");
            int t = dNum[0];
            for(int i = 0; i < 4; i++){
               // System.out.println(dNum[i]);
                //System.out.println(dNum[i+1]);
                if(min>dNum[i+1]){

                    sindex = i+1;
                    min = dNum[i+1];

                }
                //System.out.println(sindex);
            }
            System.out.print(dNum2[sindex]);
            System.out.print(dSuit[sindex]);

        }



    }


    public static int getCardValue(char x){


        if(x=='T'){
            return 10;
        }
        if(x=='J'){
            return 11;
        }
        if(x=='Q'){
            return 12;
        }
        if(x=='K'){
            return 13;
        }
        if(x=='A'){
            return 1;
        }

        int value = Character.getNumericValue(x);
        return value;
    }
}
