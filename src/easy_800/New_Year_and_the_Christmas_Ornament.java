package easy_800;

import java.util.Scanner;

public class New_Year_and_the_Christmas_Ornament {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int y=sc.nextInt();
        int b=sc.nextInt();
        int r=sc.nextInt();
        int min=Math.min(y,Math.min(b,r));
        if (min==r)min-=2;
        else if (min==b)min-=1;
        else if (r==min+1)min--;
        System.out.println(min*3+3);
    }
}
