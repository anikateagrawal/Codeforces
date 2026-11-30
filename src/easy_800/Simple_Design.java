package easy_800;

import java.util.Scanner;

public class Simple_Design {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int x=sc.nextInt();
            int k=sc.nextInt();
            while (true){
                if (sum(x)%k==0){
                    System.out.println(x);
                    break;
                }
                x++;
            }
        }
    }
    static  int sum(int n){
        int sum=0;
        while (n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
}
