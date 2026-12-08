package easy_800;

import java.util.Arrays;
import java.util.Scanner;

public class Prefix_and_Suffix_Array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            n=(n-1)+(n-1);
            String a[]=new String[n];
            for (int i=0;i<n;i++)a[i]=sc.next();
            Arrays.sort(a,(i1,i2)->i1.length()-i2.length());
            boolean f=true;
            for (int i=0;i<n-1;i+=2){
                String rev=new StringBuilder(a[i+1]).reverse().toString();
                if (!a[i].equals(rev)){
                    f=false;
                    break;
                }
            }
            System.out.println(f?"YES":"NO");
        }
    }
}
