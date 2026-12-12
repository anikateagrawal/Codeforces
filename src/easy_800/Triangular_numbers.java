package easy_800;

import java.util.Scanner;

public class Triangular_numbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean f=false;
        for (int i=1;i<=1000;i++){
            if (i*(i+1)/2==n){
                f=true;
                break;
            }
        }
        System.out.println(f?"YES":"NO");
    }
}
