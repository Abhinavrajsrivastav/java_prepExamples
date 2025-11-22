package Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streams {
    public static void main(String[] args) {
//        Stream<Integer> s1 = Stream.of(1,2,3,4,5,6);
//          List<Integer> li =   List.of(1,2,3,4,5,6);
        int[] arr = {1,2,3,4,5,6};
        Stream<Integer> s1 = Arrays.stream(arr).boxed();
//        s1.map(i->i*i).forEach(i-> System.out.print(i+" "));
//        s1.filter(i->i%2==0).forEach(i-> System.out.print(i+" "));
//        int sum = s1.reduce(0,(a,b)->a+b);

    }
}
