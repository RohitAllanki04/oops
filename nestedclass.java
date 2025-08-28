class outerclass
{
    static class innerclass
    {
        void print()
        {
            System.out.println("Hey Rohit");
        }
    }
}
class nestedclass
{
    public static void main(String args[])
    {
        outerclass.innerclass in=new outerclass().new innerclass();
        //outerclass.innerclass in=new outerclass.innerclass();(if static use before inner class)
        in.print();
    }
}
//Why can't outer classes be static?
//Top-level classes are already accessible in their package and do not need to be static to control their accessibility or instantiation.

//The static keyword for classes in Java is specifically designed for nested classes (static nested classes), not for top-level (outer) classes.

//Allowing static for outer classes would serve no practical purpose and could introduce confusion or ambiguity in the language design