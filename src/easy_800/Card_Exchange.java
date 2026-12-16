package easy_800;

import java.util.Scanner;

public class Card_Exchange {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int a[]=new int[n];
            for (int i=0;i<n;i++)a[i]=sc.nextInt();
            int f[]=new int[101];
            boolean fl=false;
            for (int i:a){
                f[i]++;
                if (f[i]>=k)fl=true;
            }
            if (fl) System.out.println(k-1);
            else System.out.println(n);
        }
    }
}
