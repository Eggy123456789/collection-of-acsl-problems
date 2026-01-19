package ACSL;

import java.util.*;

public class chmod {
    public static void main(String[] args){
        String input = "rwx, -w-, r-x";
        Scanner in = new Scanner(input);
        int x = input.length();
        if(Character.isDigit(input.charAt(0))){
            String numberOnly= input.replaceAll("[^0-9]", "");
            int t = Integer.parseInt(numberOnly);
            if(input.length()==7){
                System.out.println(octalInput(t));
            } else {
                System.out.println(binaryInput(t));
            }
        } else {
            input = input.replace(",","");
            System.out.println(stringInput(input));
        }
    }
    public static String octalInput(int octal){
        int firstDigit = Integer.parseInt(Integer.toString(octal).substring(0, 1));
        int secondDigit = Integer.parseInt(Integer.toString(octal).substring(1, 2));
        int thirdDigit = Integer.parseInt(Integer.toString(octal).substring(2, 3));
        String first = octaltobinary(firstDigit);
        String second = octaltobinary(secondDigit);
        String third = octaltobinary(thirdDigit);
        String one = "";
        String two ="";
        String three ="";
        if(first.charAt(0)=='1'){
            one="r";
        } else {
            one="-";
        }
        if(first.charAt(1)=='1'){
           two ="w";
        } else {
            two="-";
        }
        if(first.charAt(2)=='1'){
            three ="x";
        } else {
            three="-";
        }
        String c1 = one+two+three;
        if(second.charAt(0)=='1'){
            one="r";
        } else {
            one="-";
        }
        if(second.charAt(1)=='1'){
            two ="w";
        } else {
            two="-";
        }
        if(second.charAt(2)=='1'){
            three ="x";
        } else {
            three="-";
        }
        String c2 = one+two+three;
        if(third.charAt(0)=='1'){
            one="r";
        } else {
            one="-";
        }
        if(third.charAt(1)=='1'){
            two ="w";
        } else {
            two="-";
        }
        if(third.charAt(2)=='1'){
            three ="x";
        } else {
            three="-";
        }
        String c3 = one+two+three;
        return(first+" "+second+" "+third+" and " +c1 + " " +c2 + " " +c3);
    }
    public static String octaltobinary(int octalValue)
    {
        if(octalValue==0){
            return"000";
        } else if(octalValue==1){
            return"001";
        } else if(octalValue==2){
            return"010";
        } else if(octalValue==3){
            return"011";
        } else if(octalValue==4){
            return"100";
        } else if(octalValue==5){
            return "101";
        }else if(octalValue==6){
            return"110";
        } else {
            return"111";
        }

    }
    //todo is just string input
    public static String stringInput(String input){
        Scanner in = new Scanner(input);
        String first = in.next();
        String second = in.next();
        String third = in.next();
        Integer.parseInt(rwxOctal(first));
        return (rwxOctal(first) + rwxOctal(second) + rwxOctal(third) + " and " + octaltobinary(Integer.parseInt(rwxOctal(first))) + " " + octaltobinary(Integer.parseInt(rwxOctal(second))) + " " + octaltobinary(Integer.parseInt(rwxOctal(third))));
    }
    public static String binaryInput(int binary){
        String octal = convertBinarytoOctal(binary);
        int firstDigit = Integer.parseInt((octal).substring(0, 1));
        int secondDigit = Integer.parseInt((octal).substring(1, 2));
        int thirdDigit = Integer.parseInt((octal).substring(2, 3));
        String first = rwx(firstDigit);
        String second = rwx(secondDigit);
        String third = rwx(thirdDigit);

        return(octal +" and " +first + " " + second + " " + third);
    }
    public static String rwx(int in){
        if(in==0){
            return "---";
        } else if(in==1){
            return "--x";
        } else if(in==2){
            return "-w-";
        } else if(in==3){
            return "-wx";
        } else if(in==4){
            return "r--";
        } else if(in==5){
            return "r-x";
        } else if(in==6){
            return "rw-";
        } else {
            return "rwx";
        }
    }
    public static String convertBinarytoOctal(int binaryNumber) {
        int octalNumber = 0, decimalNumber = 0, i = 0;

        while (binaryNumber != 0) {
            decimalNumber += (binaryNumber % 10) * Math.pow(2, i);
            ++i;
            binaryNumber /= 10;
        }

        i = 1;

        while (decimalNumber != 0) {
            octalNumber += (decimalNumber % 8) * i;
            decimalNumber /= 8;
            i *= 10;
        }

        return Integer.toString(octalNumber);
    }
    public static String rwxOctal(String in){
        if(in.equals("---")){
            return "0";
        } else if(in.equals("--x")){
            return "1";
        } else if(in.equals("-w-")){
            return "2";
        } else if(in.equals("-wx")){
            return "3";
        } else if(in.equals("r--")){
            return "4";
        } else if(in.equals("r-x")){
            return "5";
        } else if(in.equals("rw-")){
            return "6";
        } else {
            return "7";
        }
    }
}
