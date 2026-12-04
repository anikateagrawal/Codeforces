package easy_800;

import java.util.Scanner;

public class Tokitsukaze_and_All_Zero_Sequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int a[]=new int[101];
            boolean d=false;
            int z=0;
            for (int i=0; i<n;i++){
                int v=sc.nextInt();
                a[v]++;
                if (v==0)z++;
                if (a[v]>1)d=true;
            }
            if (z>0) System.out.println(n-z);
            else if (d) System.out.println(n);
            else System.out.println(n+1);
        }
    }
}
