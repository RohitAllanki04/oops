public class lambabaexpression {
    public static void main(String[] args) {
        A obj=(s1,s2) -> System.out.println(s2+s1);
        obj.add(2,3);
    }
}

interface A {

    void add(int a,int b);
}