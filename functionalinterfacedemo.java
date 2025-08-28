class functionalinterfacedemo
{
    public static void main(String args[])
    {
A obj=new A()
{
public void show()
{
    System.out.println("showcase");
}
};
obj.show();
B o=()->System.out.println("I am show");//Lambaba expression.
o.display();
    }
}
interface B{
    void display();
}
@FunctionalInterface
interface A{
    void show();
}
//this upto java 8 then after lambab expression