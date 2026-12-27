package easy_800;

import java.util.Arrays;
import java.util.Scanner;

public class Avoid_Trygub {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            char a[]=s.toCharArray();
            Arrays.sort(a);
            System.out.println(new String(a));
        }
    }
}
