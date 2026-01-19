package ACSL;
import java.util.*;
public class fixpair {
    public static void main(String[] args) {
        String input = "5 1 0 1 2 2";
        //output is: yes 1 3
        Scanner sc = new Scanner(input);
        int length = sc.nextInt();
        int[] nums = new int[length];
        for (int i = 0; i < length; i++) {
            nums[i] = sc.nextInt();
        }
        boolean possible = true;
        //check if it's possible
        if (nums[length - 1] == 1) {
            System.out.println("No");
            System.out.println(-1);
            System.out.println(-1);
            return;
        }
        for (int i = 0; i < length - 1; i++) {
            if (nums[i] == 1 && nums[i + 1] == 1) {
                System.out.println("No");
                System.out.println(-1);
                System.out.println(-1);
                return;
            }
        }
        ArrayList<Integer> index0s = new ArrayList<Integer>();
        ArrayList<Integer> index2s = new ArrayList<Integer>();

            int swaps = 0;
            System.out.println("Yes");
            //find min number of swaps
            for (int i = 0; i < length - 1; i++) {
                if (nums[i] == 1 && nums[i + 1] == 0){
                    swaps = swaps+1;
                    index0s.add(i+1);
                }
            }
            System.out.println(swaps);
            //find index of swappable 2s
            if(nums[0]==2){
                index2s.add(0);
            }
            for(int i = 1; i < length; i++){
                if(nums[i]==2 && nums[i-1]!=1){
                    index2s.add(i);
                }
            }
            int steps = 0;
            //find min number of steps
            for(int i = 0; i < index0s.size(); i++){
                int one = index0s.get(i);
                int two = index2s.get(i);
                int t = one-two;
                t = Math.abs(t);
                steps = steps + t;
            }
            System.out.println(steps);

    }
}
