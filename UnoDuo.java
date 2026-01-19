package ACSL;

import java.util.*;
import java.io.*;


public class UnoDuo {
    public static String printResult(String piles, String hand, String drawPile) {
        String[] pileCards = piles.split(" ");
        String[] handCards = hand.split(" ");
        String[] drawCards = drawPile.split(" ");

        List<String> pile1 = new ArrayList<>(Collections.singletonList(pileCards[0]));
        List<String> pile2 = new ArrayList<>(Collections.singletonList(pileCards[1]));
        List<String> handList = new ArrayList<>(Arrays.asList(handCards));
        List<String> drawList = new ArrayList<>(Arrays.asList(drawCards));

        boolean canContinue;
        do {
            canContinue = false;

            int chosenPile = -1; // 0 for pile1, 1 for pile2
            int cardIndex = -1;

            for (int i = 0; i < handList.size(); i++) {
                String card = handList.get(i);
                boolean matchesPile1 = matches(card, pile1.get(pile1.size() - 1));
                boolean matchesPile2 = matches(card, pile2.get(pile2.size() - 1));

                if (matchesPile1 || matchesPile2) {
                    if (matchesPile1 && matchesPile2) {
                        chosenPile = 0;
                    } else {
                        chosenPile = matchesPile1 ? 0 : 1;
                    }
                    cardIndex = i;
                    break;
                }
            }

            if (chosenPile == -1) {
                break;
            }

            String playedCard = handList.remove(cardIndex);
            if (chosenPile == 0) {
                pile1.add(playedCard);
            } else {
                pile2.add(playedCard);
            }
            canContinue = true;

            boolean playedInStep2;
            do {
                playedInStep2 = false;
                for (int i = 0; i < handList.size(); i++) {
                    String currentCard = handList.get(i);
                    String topCard = (chosenPile == 0) ? pile1.get(pile1.size() - 1) : pile2.get(pile2.size() - 1);
                    if (matches(currentCard, topCard)) {
                        handList.remove(i);
                        if (chosenPile == 0) {
                            pile1.add(currentCard);
                        } else {
                            pile2.add(currentCard);
                        }
                        playedInStep2 = true;
                        break;
                    }
                }
            } while (playedInStep2);

            while (handList.size() < 7 && !drawList.isEmpty()) {
                handList.add(drawList.remove(0));
            }

        } while (canContinue);

        String topPile1 = pile1.get(pile1.size() - 1);
        String topPile2 = pile2.get(pile2.size() - 1);
        return handList.size() + " " + topPile1 + " " + topPile2;
    }

    public static boolean matches(String card1, String card2) {
        if (card1.length() == 1) {
            char wildChar = card1.charAt(0);
            return card2.indexOf(wildChar) != -1;
        } else if (card2.length() == 1) {
            char wildChar = card2.charAt(0);
            return card1.indexOf(wildChar) != -1;
        }

        int matchCount = 0;
        if (card1.charAt(0) == card2.charAt(0)) matchCount++;
        if (card1.charAt(1) == card2.charAt(1)) matchCount++;
        if (card1.charAt(2) == card2.charAt(2)) matchCount++;
        return matchCount == 2;
    }

    public static void main(String[] args) {
        String piles = "R4S B3O";
        String hand = "R3X T B1T R1X B3X B1X Y4O";
        String drawPile = "B4X Y3O B4T G2X B B3T";

        String result = printResult(piles, hand, drawPile);
        System.out.println(result);
    }
}

