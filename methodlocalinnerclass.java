class outerclass{
    void outermethod()
    {
        final String value="it's me java";
        System.out.println("outer class");
        class innerclass{
            void print()
            {
                System.out.println("welcome back Rohit,"+value);
            }
        }
        innerclass in=new innerclass();
        in.print();
    }
}
class methodlocalinnerclass{
    public static void main(String args[])
    {
    outerclass out=new outerclass();
    out.outermethod();
    }
}