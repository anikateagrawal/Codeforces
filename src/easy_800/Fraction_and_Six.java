package easy_800;

import java.util.Scanner;

public class Fraction_and_Six {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            String p=sc.next();
            String q=sc.next();
            int f1[]=new int[26];
            int f2[]=new int[26];
            for (int i=0;i<n;i++){
                char ch=p.charAt(i);
                f1[ch-'a']++;
            }
            for (int i=0;i<m;i++){
                char ch=q.charAt(i);
                f2[ch-'a']++;
            }
            boolean f=true;
            for (int i=0;i<26;i++){
                if (i==8|| i==18||i==23){
                    if (f1[i]-f2[i]!=1){
                        f=false;
                        break;
                    }
                }
                else if (f1[i]!=f2[i]){
                    f=false;
                    break;
                }
            }
            System.out.println(f?"YES":"NO");
        }
    }
}
