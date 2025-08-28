public class construtor {
    public static void main(String args[])
    {
   student s1=new student();
   System.out.println(s1.getroll()+" : "+s1.getname());
   student s2=new student(13,"prasad");
   System.out.println(s2.getroll()+" : "+s2.getname());//not private access modifier need to uses getter method directly use to access.

    }
}
class student
{
    private int roll;
    private String name;

    public student()
    {
        System.out.println("Default construtor");
        roll =12;
        name="SHoban";
    }

    public student(int a,String n)
    {
        System.out.println("parameterized construtor");
        roll=a;
        name=n;
    }
    public int getroll()
    {
        return roll;
    }
    public String getname()
    {
        return name;
    }
}