package easy_800;

import java.util.Scanner;

public class Dungeon_Equilibrium {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int f[]=new int[n+1];
            int d=0;
            for (int i=0;i<n;i++){
                int v=sc.nextInt();
                f[v]++;
            }
            for (int i=0;i<f.length;i++){
                if (f[i]>i){
                    d+=f[i]-i;
                }
                else if(f[i]<i) d+=f[i];
            }
            System.out.println(d);
        }
    }
}
