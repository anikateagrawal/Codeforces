package easy_800;
import java.util.*;
import java.io.*;
public class Candies {
    public static void main(String[] args) {


        Scanner s=new Scanner(System.in);
        PrintWriter out=new PrintWriter(System.out);
        int t=s.nextInt();
        for(int ii=0;ii<t;ii++){
            int n=s.nextInt();
            if(n==1){
                out.println(1);
                continue;
            }
            if(n%2==0){
                out.println(-1);

            }else{
                String str=Integer.toBinaryString(n);
                int l=str.length();
                out.println(l-1);
                for(int i=0;i<l-1;i++){
                    if(str.charAt(i)=='1'){
                        out.print("2 ");
                    }else{
                        out.print("1 ");
                    }
                }
                out.println();
            }

        }
        out.flush();

    }
}
