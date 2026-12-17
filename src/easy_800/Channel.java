package easy_800;

import java.util.Scanner;

public class Channel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int a=sc.nextInt();
            int q=sc.nextInt();
            String s=sc.next();
            int p=0;
            boolean c=a>=n;
            int st=a;
            for (char ch:s.toCharArray()){
                if (ch=='+'){
                    p++;
                    a++;
                    if (a>=n){
                        c=true;
                    }
                }
                else a--;
            }
            if (c) System.out.println("YES");
            else if (st+p>=n) System.out.println("MAYBE");
            else System.out.println("NO");
        }
    }
}
