// if you used in project can use d for restiction
public class sealedclassdemo {// subsprictaption like purpose
    public static void main(String args[])
    {

    }
}

sealed class A extends Thread implements Clonable permits B,c{

}
sealed class B extends A permits D{// anyone can extend class if used non sealed 

}
final class c extends A{//no can extends

}
final class D extends B{

}
class e{

}

sealed interface X permits Y{

}
sealed interface Y extends X{

} 