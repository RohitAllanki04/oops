import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class rohitexpection extends Exception{//custom exception
    public rohitexpection(String s)
    {
        super(s);//or
        System.out.println(s);
    }
}
public class trycatch {
public static void main(String args[]) throws IOException
{
    int i=20;
    int j=0;
    for(int k=0;k<20;k++){
    try{
        if (k%5==0) throw new rohitexpection("i don't want print multiple of five");
        System.out.println(i/k);
       //System.out.println("Not");
        
    }
    catch(ArithmeticException e)
    {
        System.out.println("divide by zero"+e);
    }
    catch(rohitexpection e)
    {
        System.out.println("Something went wrong"+ e);
    }
}
    try{
        System.out.println(25/5);
        System.out.println("Not");
    }
    catch(Exception e)
    {
        System.out.println("divide by zero");
    }
    finally{
        System.out.println("final block");//try block but not ready to use catch then definitly use finally block
    }

    try( BufferedReader bf=new BufferedReader(new InputStreamReader(System.in)))
    {

    }//it try with resourses close automative after try block. 
}
}
