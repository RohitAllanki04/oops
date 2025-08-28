class needofinterfaceorabstractclass{
    public static void main(String args[])
    {
Developer rohit=new Developer();
laptop lap=new laptop();
desktop des=new desktop();
rohit.devapp(des);
    }
}

interface computer{
    void code();
}

class laptop implements computer{
 public void code()
 {
    System.out.println("Work in laptop");
 }
}
class desktop implements computer{
    public void code()
    {
System.out.println("Work in Desktop");
    }
}
class Developer{
    public void devapp(computer lap)
    {
        lap.code();
    }
}