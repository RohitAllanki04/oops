abstract class A{
   final int a=10;
   static int c=11;
   abstract void display();
}
class b extends A{
    void display()
    {
        System.out.println("hey i am abstract method "+a+" "+c);
    }
}
class c{
    void test()
    {
        System.out.println("hey i am abstract method--derived class test method");
    }
}
class abstractclass{
public static void main(String args[])
{
b ob=new b();// A ob=new b();
b.c=13;
ob.display();
System.out.println(b.c);
}
}
