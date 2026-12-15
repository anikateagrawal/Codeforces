package easy_800;

import java.util.Scanner;

public class PolandBall_and_Hypothesis {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if (n==1) System.out.println(3);
        else if (n%2==1) System.out.println(n);
        else System.out.println(n-2);
    }
}
