package ACSL;
import java.util.*;

public class fibclock {
    public static void main(String[] args){
        String input = "W R G G G";
        Scanner in = new Scanner(input);
        int red = 0;
        int green = 0;
        int blue = 0;
        String first = in.next();
        String second = in.next();
        String third = in.next();
        String fourth = in.next();
        String fifth = in.next();
        if(first.equals("R")){
            red = red+1;
        } else if(first.equals("W")){

        } else if(first.equals("G")){
            green = green+1;
        } else{
            blue=blue+1;
        }

        if(second.equals("R")){
            red = red+1;
        } else if(second.equals("W")){

        } else if(second.equals("G")){
            green = green+1;
        } else{
            blue=blue+1;
        }

        if(third.equals("R")){
            red = red+2;
        } else if(third.equals("W")){

        } else if(third.equals("G")){
            green = green+2;
        } else{
            blue=blue+2;
        }

        if(fourth.equals("R")){
            red = red+3;
        } else if(fourth.equals("W")){

        } else if(fourth.equals("G")){
            green = green+3;
        } else{
            blue=blue+3;
        }

        if(fifth.equals("R")){
            red = red+5;
        } else if(fifth.equals("W")){

        } else if(fifth.equals("G")){
            green = green+5;
        } else{
            blue=blue+5;
        }
        //above works

        int hours = red+blue;
        int minutes = (green+blue)*5;

        if(minutes>=60) {
            while (minutes >= 60) {
                minutes = minutes - 60;
                hours = hours + 1;
            }
        }
        if(hours>=12){
            hours = hours %12;
        }

        if(hours>9 && minutes >9){
            System.out.println(hours + ":" + minutes);
        } else if(hours>9 && minutes < 10){
            System.out.println(hours + ":0" +minutes);
        } else if(minutes>9){
            System.out.println("0" + hours +":" +minutes);
        } else {
            System.out.println("0" + hours +":0" +minutes);
        }


    }

}
