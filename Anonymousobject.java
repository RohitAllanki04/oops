//it object doesn't have name and no reference variables in static memory.

class Anonymousobject{
    void sum(int a,int b)
    {
        System.out.println(a+b);
    }
    public static void main(String args[])
    {
        new Anonymousobject().sum(5,4);
    }
}