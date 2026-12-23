package easy_800;

import java.util.Scanner;

public class Flag {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int mat[][]=new int[n][m];
        for (int i=0;i<n;i++){
            String s=sc.next();
            for (int j=0;j<m;j++){
                mat[i][j]=s.charAt(j)-'0';
            }
        }
        boolean fl=true;
        int p=-1;
        for (int i=0;i<n;i++){
            if (mat[i][0]==p){
                fl=false;
                break;
            }
            p=mat[i][0];
            for (int j=1;j<m;j++){
                if (mat[i][j]!=p){
                    fl=false;
                    break;
                }
            }
            if (!fl)break;
        }
        System.out.println(fl?"YES":"NO");
    }
}
