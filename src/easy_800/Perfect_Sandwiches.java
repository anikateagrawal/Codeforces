package easy_800;

import java.util.Scanner;

public class Perfect_Sandwiches {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int a=sc.nextInt();
            int b=sc.nextInt();
            if (a>=2*b) System.out.println(b);
            else if (a<=b) System.out.println(-1);
            else {
                System.out.println(a-b);
            }
        }
    }
}
