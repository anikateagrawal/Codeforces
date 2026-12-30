package easy_800;

import java.util.Scanner;

public class Stubborn_Pen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            int ans=0;
            char p='B';
            for (int i=0;i<n;i++){
                char ch=s.charAt(i);
                if (ch==p){
                    ans++;
                }
                p=ch;
            }
            System.out.println(ans);
        }
    }
}
