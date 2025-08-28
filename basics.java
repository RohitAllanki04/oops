import java.io.BufferedReader;
import java.io.IOException;
import java.lang.*;
import java.io.InputStreamReader;


public class basics {
    public static void main(String a[]) throws IOException 
    {
  //      //System.out.println("Enter a number");
  //      //int num=System.in.read();// takes single character
  //      //int num0=0;
        //System.out.println(num0-num);// Ascii value //real value subtracts form 48
     
        InputStreamReader in=new InputStreamReader(System.in);
        BufferedReader bf=new BufferedReader(in);//here we give file

        int num1=Integer.parseInt(bf.readLine());

        System.out.println(num1);

        bf.close();


    }
}
