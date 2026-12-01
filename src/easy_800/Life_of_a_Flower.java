package easy_800;

import java.util.Scanner;

public class Life_of_a_Flower {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            int a[]=new int[n];
            for (int i=0;i<n;i++)a[i]=sc.nextInt();
            int h=1;
            boolean d=false;
            int p=-1;
            for (int i=0;i<n;i++){
                if (a[i]==1){
                    if (p==1) h+=5;
                    else h+=1;
                }
                else {
                    if (p==1) p=0;
                    else if (p==0)d=true;
                }
                p=a[i];
            }
            if (d) System.out.println(-1);
            else System.out.println(h);
        }
    }
}
