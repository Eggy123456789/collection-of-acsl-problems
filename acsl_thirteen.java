package ACSL;

import java.util.*;
import java.io.*;

public class acsl_thirteen {
    public static void main(String[] args) {
        int players = 3;
        String p1 = "JC 6C QD AH 8H TS 5D JD 7D 8D 9C 6H QS 9H 4H KH KS";
        String p2 = "9D 7S JS 2S 8C TC JH 7C TD 4D 6D 4C 5S 3H 2D 3C 6S";
        String p3 = "QC 2H AC KC 5H TH KD AD AS 4S 3S 9S 8S 5C 2C QH 3D";


        List<String> cards = new ArrayList<String>();
        cards.add(p1);
        cards.add(p2);
        cards.add(p3);
        String ans = "";
        for(int i = 0; i < players; i++){
            String t = cards.get(i);
            t=t.replaceAll("[CDHS]","");
            t=t.replaceAll("[2]", "15");
            t=t.replaceAll("[T]",  "10");
            t=t.replaceAll("[J]", "11");
            t=t.replaceAll("[Q]", "12");

            t=t.replaceAll("[K]", "13");
            t=t.replaceAll("[A]", "14");

            String[] tArray = t.split(" ");
            int[] hArray = new int[tArray.length];


            for (int j = 0; j < tArray.length; j++) {
                hArray[j] = Integer.parseInt(tArray[j]);
            }
            Arrays.sort(hArray);
            String t2 = "";
            for (int num : hArray) {
                t2 = t2 +String.valueOf(num) + " ";
            }

            t2 = t2.trim();
            cards.set(i, t2);
        }


        boolean play = true;
        int player = 0;
        int min = 2;
        int pass = 0;
        int kHigh = findXoaK(player, cards.get(player));
        boolean[] temp = new boolean[cards.size()];
        while(play == true){

            if (player >= cards.size()) {
                player = 0;
            }
            int rCard = removeCard(kHigh, cards.get(player), min);

            if (rCard == -1) {
                pass = pass + 1;
                player += 1;
                if (pass == cards.size()) {
                    player = player-1;
                    kHigh = findXoaK(player, cards.get(player));
                    min = 0;
                    pass = 0;



                }
            } else {

                min = rCard;
                pass = 0;
                String t = cards.get(player);
                String r = String.valueOf(rCard);
                for (int i = 0; i < kHigh; i++) {
                    t = t.trim();
                    t = t.replaceFirst(r, "");
                }

                cards.set(player, t);
                if (t.isBlank()) {
                    cards.remove(player);
                    ans = ans + String.valueOf(player+1) + " ";
                    temp[player] = true;
                    if (cards.size() == 1) {
                        for(int i = 0; i < temp.length; i++){
                            if(temp[i]==false)
                                ans = ans + String.valueOf(i+1);
                        }
                        play = false;
                    }
                }
                player += 1;

            }

        }
        System.out.println(ans);

    }
    public static int findXoaK(int player, String hand){
        hand = hand.trim().replaceAll(" +", " ");
        String[] tArray = hand.split(" ");
        int[] hArray = new int[tArray.length];


        for (int i = 0; i < tArray.length; i++) {
            hArray[i] = Integer.parseInt(tArray[i]);
        }

        int n = hArray.length;
        int max = 0;

        for (int i = 0; i < n; i++){
            int count = 0;
            for (int j = 0; j < n; j++){
                if (hArray[i] == hArray[j]){
                    count++;
                }
            }

            if (count > max){
                max = count;
            }
        }

        return max;
    }

    public static int removeCard(int c, String hand, int min){
        hand = hand.trim().replaceAll(" +", " ");
        String[] tArray = hand.split(" ");
        int[] hArray = new int[tArray.length];


        for (int i = 0; i < tArray.length; i++) {
            hArray[i] = Integer.parseInt(tArray[i]);
        }
        int count = 0;
        for(int i = min+1; i < 16; i++){
            for(int j = 0; j < hArray.length; j++){
                if(hArray[j] == i){
                    count = count+1;
                }
            }
            if(count==c){
                return i;
            }
            count = 0;
        }
        return -1;
    }
}
