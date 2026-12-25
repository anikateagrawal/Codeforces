package easy_800;

import java.util.Scanner;

public class LLPS {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);

        String str=in.nextLine();
        char res=str.charAt(0);

        for(int i=1;i<str.length();i++){

            if(res<str.charAt(i)) res=str.charAt(i);

        }

        for(char i:str.toCharArray()){
            if(i==res) System.out.print(i);
        }
    }
}
