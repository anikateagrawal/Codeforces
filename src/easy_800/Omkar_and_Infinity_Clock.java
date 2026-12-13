package easy_800;

import java.util.Arrays;
import java.util.Scanner;

public class Omkar_and_Infinity_Clock {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int k=(int)(sc.nextLong()%2);
            if (k==0)k+=2;
            int a[]=new int[n];
            for (int i=0;i<n;i++)a[i]=sc.nextInt();
            for (int i=0;i<k;i++){
                int max= Arrays.stream(a).max().getAsInt();
                for (int j=0;j<n;j++){
                    a[j]=max-a[j];
                }
            }
            for (int i:a) System.out.print(i+" ");
            System.out.println();
        }
    }
}
