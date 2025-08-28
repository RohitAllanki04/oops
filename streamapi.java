import java.util.*;
import java.util.stream.Stream;
public class streamapi {
    public static void main(String args[])
    {
        List<Integer> nums=Arrays.asList(4,5,6,7,8);
        nums.forEach(n -> System.out.println(n));// for each method
        Stream<Integer> s1=nums.stream();// it will not effect the original nums.you can do any filter on this.
        //s1.forEach(n -> System.out.println(n));// but you use strean only one time(s1 one time like that)
        Stream<Integer> s2=s1.filter(n -> n%2==0);
        Stream<Integer> s3=s2.map(n -> n+2);
        int result=s3.reduce(0,(c,e) -> c+e);
        System.out.println(result);

       int r= nums.stream()
            .filter(n-> n%2==0)
            .map(n -> n+2)
            .reduce(0,(c,e) -> c+e);
    
            System.out.println(r);
    }
}
