package easy_800;

import java.util.Arrays;
import java.util.Scanner;

public class Three_Piles2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int a[]={sc.nextInt(),sc.nextInt(),sc.nextInt()};
            Arrays.sort(a);
            if (a[0]==a[1]-1 && a[0]==a[2]-2) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
