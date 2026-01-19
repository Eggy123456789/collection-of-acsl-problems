package ACSL;
import java.util.*;

        /*PROMPT: ACSL Ninety-Nine is a two-player card game played with a standard deck of 52-
        cards (2 – 9, T, J, Q, K, A). To start, each player is dealt 3 cards and the remaining cards are
        placed face down on the table (the pile). In an actual game the point total is set to zero, but for
        this program an initial point total will be given. Each player in turn puts down one card and
        changes the point total according to the point value of his card and then selects a card from the
        top of the pile. Each card adds its face value in points (e.g. a 5 is worth five points, a T is worth
        10 points, a J is worth 11 points, a Q is worth 12 points, a K is worth 13 points and an A is
        worth 14 points) except for certain cards that have special values or meanings:
        9 is a pass (and does not change point total).
        T subtracts 10 points from the total.
        An A adds either 1 or 14 to the point total. The 14 is played first as long as it does not put the point total over 99.
        Cards are played using the following rule: Play the largest face value card.
        The game ends when the card played puts the point total over 99.
*/

public class acsl99 {
    public static void main(String[] args){
        String input = "70, T, Q, 9, 9, A, Q, J, K, Q, T";
        input = input.replaceAll("\\s", "");

        //System.out.println(input);

        input = input.replace(",", " ");
        //System.out.println(input);
        Scanner in = new Scanner(input);


        int points = in.nextInt();

        int[] player = new int[3];
        player[0] = getCardValue(in.next());
        player[1] = getCardValue(in.next());
        player[2] = getCardValue(in.next());
        int isPlayer = 0;
        //it is player turn when isplayer is even

        while (points < 100){
            //System.out.println(points);
            //System.out.println(Arrays.toString(player));

            if(isPlayer%2==0) {
                points = card(points, largest(player));
                //System.out.println("Player played: " +largest(player));
                Arrays.sort(player);
                int pt = getCardValue(in.next());
                player[2] = pt;
                //System.out.println("Player picks: " + pt);
                //player turn done

            } else {
                int pt = getCardValue(in.next());
                points = card(points, pt);
                //System.out.println("Dealer plays: " +pt);
            }
            isPlayer++;
        }


        //System.out.println(isPlayer);
        //end message
        if(isPlayer%2==0){
            System.out.println(points + ", player");
        } else {
            System.out.println(points + ", dealer");
        }

    }




    //helper functions
    public static int getCardValue(String x){


        if(x.equals("T")){
            return 10;
        }
        if(x.equals("J")){
            return 11;
        }
        if(x.equals("Q")){
            return 12;
        }
        if(x.equals("K")){
            return 13;
        }
        if(x.equals("A")){
            return 14;
        }

        int value = Integer.parseInt(x);
        return value;
    }
    public static int largest(int[] arr) {
        int i;

        // Initialize maximum element
        int max = arr[0];

        // Traverse array elements from second and
        // compare every element with current max
        for (i = 1; i < arr.length; i++)
            if (arr[i] > max)
                max = arr[i];

        return max;
    }
    public static int card(int p, int in){

        if(in==9){
            return p;
        }
        if(in==10){
            return(p=p-10);
        }
        if (in==14){
            if(p+14<=99){
                return(p=p+14);
            } else {
                return(p=p+1);
            }
        }
        return(p+in);

    }

}
