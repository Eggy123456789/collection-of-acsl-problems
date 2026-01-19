package ACSL;

public class binarycounting {
    public static void main (String[] args) {
        String s = "Roses are red.";
        String asciiBinary = getAsciiBinary(s);
        System.out.println(asciiBinary);
        boolean go = true;
        int i = 0;
        while(go==true){
            String binCheck = Integer.toBinaryString(i);

            int index = asciiBinary.indexOf(binCheck);
            if (index == -1) {
                go = false;
            }
            else {
                asciiBinary = asciiBinary.substring(0, index) +asciiBinary.substring(index + binCheck.length());
                asciiBinary = removeLast(asciiBinary, binCheck);

                i = i+1;
            }

        }
        //System.out.println(asciiBinary);
        //System.out.println(asciiBinary.equals("0000110000011000010010010000000001000100"));
    }


    public static String getAsciiBinary(String str) {
        byte[] bytes = str.getBytes();
        StringBuilder binary = new StringBuilder();
        for (byte b : bytes) {
            int val = b;
            for (int i = 0; i < 8; i++) {
                binary.append((val & 128) == 0 ? 0 : 1);
                val <<= 1;
            }
        }
        return binary.toString();
    }

    public static String removeLast(String string, String substring) {
        int index = string.lastIndexOf(substring);
        if (index == -1) {
            return string;
        }
        return string.substring(0, index) + string.substring(index+substring.length());
    }

}
