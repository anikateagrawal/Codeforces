package easy_800;

import java.util.Scanner;

public class Marketing_Scheme {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int l=sc.nextInt();
            int r=sc.nextInt();
            if(r>=l*2) System.out.println("NO");
            else System.out.println("YES");
        }
    }
}
