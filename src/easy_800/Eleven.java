package easy_800;

import java.util.Scanner;

public class Eleven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean fib[]=new boolean[1001];
        int a=0,b=1;
        while (a<fib.length){
            fib[a]=true;
            int c=a+b;
            a=b;
            b=c;
        }
        int n=sc.nextInt();
        StringBuilder s=new StringBuilder();
        for (int i=1;i<=n;i++){
            if (fib[i])s.append("O");
            else s.append("o");
        }
        System.out.println(s);
    }
}
