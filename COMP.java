package ACSL;

public class COMP {
    class Result {

        /*
         * Complete the 'countLargestDigit' function below.
         *
         * The function is expected to return an INTEGER.
         * The function accepts following parameters:
         *  1. INTEGER num
         *  2. INTEGER base
         *  3. INTEGER start
         */

        public static int countLargestDigit(int num, int base, int start) {

            int[] nums = new int[num];
            nums[0] = start;
            int c = 1;
            int ans = 0;
            String h = Integer.toString(start);


            for(int i = start+1; i < num+start;i++){
                nums[c] = Integer.parseInt(increase(h, base));
                h = increase(h, base);
                c=c+1;
            }



            for(int i = 0; i < nums.length; i++){
                ans = ans+ countoccurrences(nums[i], base-1);
            }
            return(ans);
        }

        public static String increase(String v, int targetBase) {
            return Integer.toString(Integer.parseInt(v, targetBase) + 1, targetBase);
        }

        public static int countoccurrences(int n, int d){
            int count = 0;

            while (n > 0){


                count = (n % 10 == d) ?
                        count + 1 : count;
                n = n / 10;
            }


            return count;
        }



    }
}
