public class encapsulation {
    public static void main(String args[])
    {
    Human h=new Human();
    System.out.println(h.getname()+" : "+h.getage());

    student s=new student();
    s.setroll(20057);
    s.setname("Allanki");
    System.out.println(s.getname()+" : "+s.getroll());
    }
}
class Human
{
    private int age=10;
    private String name="rohit";

    public int getage()
    {
        return age;
    }
    public String getname()
    {
        return name;
    }
}
class student
{
    private int roll;
    private String name;

    public int getroll()
    {
        return roll;
    }
    public void setroll(int r)
    {
        roll=r;//this.roll=r;
    }
    public String getname()
    {
        return name;
    }
    public void setname(String n)
    {
        name=n;
    }
}