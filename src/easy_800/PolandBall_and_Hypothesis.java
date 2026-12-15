package easy_800;

import java.util.Scanner;

public class PolandBall_and_Hypothesis {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if (n+2>1000) System.out.println(n-2);
        else System.out.println(n+2);
    }
}
