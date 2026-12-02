package easy_800;

import java.util.Scanner;

public class Robots {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        int t= scanner.nextInt();
        while(t-->0) {
            int n= scanner.nextInt();
            int m= scanner.nextInt();
            int xi=n;
            int yi=m;
            int xj=n;
            int yj=m;
            for(int i=0; i<n; i++) {
                String input= scanner.next();
                for(int j=0; j<m; j++) {
                    if(input.charAt(j)=='R') {
                        if(i<xi) {
                            xi=i; yi=j;
                        }

                        if(j<yj) {
                            xj=i; yj=j;
                        }
                    }
                }
            }
            if(xi==xj && yi==yj) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
