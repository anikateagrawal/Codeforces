package easy_800;

import java.util.Scanner;

public class Rounding {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if (n%10<6)n-=n%10;
        else n+=10-n%10;
        System.out.println(n);
    }
}
