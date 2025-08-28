// class -- class -->extends
//class -- interface-->implements
// interface--interface-->extends

interface A{
int a=10;//final(non changable and static)
void show();//by default it is public abstract method;
}
interface Y{
    void display();
}
interface Z{
    void iamshow();
}
interface K extends Y{

}
class B implements A,Y,K{
   public void show()
    {
        System.out.println("I am show");
    }
    public void display()
    {
        System.out.println("I am dispaly");
    }
    public void iamshow()
    {
        System.out.println("I show");
    }
}
class interfacedemo{
    public static void main(String args[])
    {
    A obj=new B();
    B o=new B();
    obj.show();
    o.display();
    }
}