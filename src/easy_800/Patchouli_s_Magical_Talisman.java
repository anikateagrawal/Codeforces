package easy_800;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Patchouli_s_Magical_Talisman {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            List<Integer> e=new ArrayList<>();
            List<Integer> o=new ArrayList<>();
            for (int i=0;i<n;i++){
                int a=sc.nextInt();
                if (a%2==0)e.add(a);
                else o.add(a);
            }
            if (o.size()>0) System.out.println(e.size());
            else{
                int min=50;
                for (int ev:e){
                    int c=0;
                    while (ev%2==0){
                        c++;
                        ev/=2;
                    }
                    min=Math.min(min,c);
                }
                min+=e.size()-1;
                System.out.println(min);
            }
        }
    }
}
