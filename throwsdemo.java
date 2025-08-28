class A{
 public void show() throws ClassNotFoundException{
    Class.forName("demo");//if have throwsdemo
 }
}

public class throwsdemo {
    public static void main(String a[])//if throws here jvm calls the main function right ,that stop run;
    {
  A obj=new A();
  try{
  obj.show();
  }catch(ClassNotFoundException e){
 e.printStackTrace();
  }

    }
}
