package ACSL;
import java.util.*;

public class targets {
    public static void main(String[] args) {
        String targets = "13 21 41 42 44";

        ArrayList<Integer> ts = new ArrayList<Integer>();
        Scanner in = new Scanner(targets);
        while (in.hasNextInt()){
            ts.add(in.nextInt());
        }
        char[] row1 = new char[ts.size()];
        char[] col1 = new char[ts.size()];
        String a = targets.replaceAll("[^0-9]", "");
        int c1 = 0;
        for (int i = 0; i < a.length()/2; i++){
            row1[i] = a.charAt(c1);
            c1=c1+1;
            col1[i] = a.charAt(c1);
            c1=c1+1;
        }
        int[] row = new int [ts.size()];
        int[] col = new int [ts.size()];
        int[] arrow = new int [ts.size()];
        for(int i = 0; i < ts.size(); i++){
            row[i] = row1[i] - '0';
            col[i] = col1[i] - '0';
            arrow[i] = 8;
        }
        int dl = row.length;
        for(int i = 0; i < row.length; i++){
            int r = row[i];
            int c =col[i];
            for(int j = 0; j < row.length; j++){
                if(row[j]==r&& col[j]>c){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
            for(int j = 0; j < row.length; j++){
                if(row[j]==r&& col[j]<c){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
            for(int j = 0; j < col.length; j++){
                if(col[j]==c && row[j]>r){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
            for(int j = 0; j < col.length; j++){
                if(col[j]==c && row[j]<r){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
            for(int j = 0; j < dl; j++){
                if(r-row[j]==c-col[j]&&r-row[j]>0&&c-col[j]>0){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
            for(int j = 0; j < dl; j++){
                if(r-row[j]==c-col[j]&&r-row[j]<0 && c-col[j]<0){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
            for(int j = 0; j < dl; j++){
                if(r-row[j]==-1*(c-col[j]) && r-row[j]>0 && c-col[j] < 0){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
            for(int j = 0; j < dl; j++){
                if(r-row[j]==-1*(c-col[j]) && r-row[j]<0 && c-col[j]>0){
                    arrow[i] = arrow[i]-1;
                    break;
                }
            }
        }



        int max = arrow[0];
        String out = "";
        for(int i = 0; i < arrow.length; i++){
            if(max<arrow[i]){
                max=arrow[i];
            }
        }
        for(int i = 0; i < arrow.length; i++){
            if(arrow[i]==max){
                out = out + row1[i] + col1[i] +" ";
            }
        }

        Scanner od = new Scanner(out);
        String aOutput = "";
        ArrayList<Integer> bs = new ArrayList<>();
        while(od.hasNextInt()){
            bs.add(od.nextInt());
        }
        Collections.sort(bs);
        for (int i = 0; i < bs.size(); i++){
            String tmp = Integer.toString(bs.get(i));
            aOutput = aOutput + tmp + " ";
        }
        od.close();
        in.close();
        System.out.println(aOutput.trim());

    }
}
