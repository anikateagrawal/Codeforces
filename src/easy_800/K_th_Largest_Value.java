package easy_800;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class K_th_Largest_Value {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        int a[]=new int[n];
        for (int i=0;i<n;i++)a[i]=sc.nextInt();
        Set<Integer> o=new HashSet<>();
        Set<Integer> z=new HashSet<>();
        for (int i=0;i<n;i++){
            if (a[i]==0)z.add(i);
            else o.add(i);
        }
        while (q-->0){
            int type=sc.nextInt();
            int v=sc.nextInt();
            if (type==1){
                v--;
                if (o.contains(v)){
                    o.remove(v);
                    z.add(v);
                }
                else {
                    z.remove(v);
                    o.add(v);
                }
            }
            else {
                if (v>o.size()) System.out.println(0);
                else System.out.println(1);
            }
        }
    }
}
