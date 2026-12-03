package easy_800;

import java.util.Arrays;
import java.util.Scanner;

public class Maximum_Cake_Tastiness {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int ar[]=new int[n];
            for(int i=0;i<n;i++){
                ar[i]=sc.nextInt();
            }
            Arrays.sort(ar);
            System.out.println(ar[n-1]+ar[n-2]);
        }
    }
}
