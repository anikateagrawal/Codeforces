package easy_800;

import java.util.Arrays;
import java.util.Scanner;

public class Copy_paste {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int a[]=new int[n];
            for (int i=0;i<n;i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a);
            int ans=0;
            for (int i=1;i<n;i++){
                int d=Math.max(0,k-a[i]);
                ans+=d/a[0];
            }
            System.out.println(ans);
        }
    }
}
