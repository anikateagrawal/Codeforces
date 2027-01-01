package easy_800;

import java.util.Scanner;

public class Avoid_Local_Maximums {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int a[]=new int[n];
            for (int i=0;i<n;i++)a[i]=sc.nextInt();
            int m=0;
            for (int i=2;i<n;i++){
                if (a[i]<a[i-1] && a[i-1]>a[i-2]){
                    m++;
                    if (i<n-1)a[i]=Math.max(a[i-1],a[i+1]);
                    else a[i]=a[i-1];
                }
            }
            System.out.println(m);
            for (int i:a) System.out.print(i+" ");
            System.out.println();
        }
    }
}
