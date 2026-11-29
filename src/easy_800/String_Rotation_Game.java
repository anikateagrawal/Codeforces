package easy_800;

import java.util.Scanner;

public class String_Rotation_Game {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t= sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            boolean fl=false;
            int b=1;
            int c=1;char p=s.charAt(0);
            for (int i=1;i<n;i++){
                if (s.charAt(i)==p){
                    c++;
                    fl=true;
                }
                else {
                    p=s.charAt(i);
                    c=1;
                    b++;
                }
            }
            if (fl && s.charAt(0)!=s.charAt(n-1)){
                System.out.println(b+1);
            }
            else System.out.println(b);
        }
    }
}
