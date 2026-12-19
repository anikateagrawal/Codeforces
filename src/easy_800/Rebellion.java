package easy_800;

import java.util.Scanner;

public class Rebellion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int a[]=new int[n];
            for (int i=0;i<n;i++)a[i]=sc.nextInt();
            int i=0,j=n-1;
            int ans=0;
            while (i<j){
                if (a[i]==0){
                    i++;
                    continue;
                }
                if (a[j]==1){
                    j--;
                    continue;
                }
                ans++;
                i++;j--;
            }
            System.out.println(ans);
        }
    }
}
