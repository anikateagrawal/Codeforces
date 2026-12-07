package easy_800;

import java.util.Scanner;

public class Distinct_Buttons {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            int n=sc.nextInt();
            boolean allXPos=true,allXNeg=true;
            boolean allYPos=true,allYNeg=true;
            for (int i=0;i<n;i++){
                int x=sc.nextInt();
                int y=sc.nextInt();
                if (x<0)allXPos=false;
                if (x>0)allXNeg=false;
                if (y<0)allYPos=false;
                if (y>0)allYNeg=false;
            }
            if (allXNeg||allXPos||allYNeg||allYPos) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
