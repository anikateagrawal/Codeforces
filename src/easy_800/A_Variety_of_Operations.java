package easy_800;

import java.util.Scanner;

public class A_Variety_of_Operations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int c=sc.nextInt();
            int d=sc.nextInt();
            if(c==d){
                if (c==0) System.out.println(0);
                else System.out.println(1);
            }
            else {
                if (Math.abs(c-d)%2==1) System.out.println(-1);
                else System.out.println(2);
            }
        }
    }
}
