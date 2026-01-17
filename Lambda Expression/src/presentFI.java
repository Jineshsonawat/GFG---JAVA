import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class presentFI {

    public static void main(String[] args) {

//        Predicate
        Predicate<Integer> p = a -> a > 0;
        System.out.println(p.test(10));

//        Consumer
        Consumer<String> c = str -> System.out.println("Hello " + str);
        c.accept("Jinesh");

//        Function
        Function<String, Integer> f = str -> str.length();
        System.out.println(f.apply("Jinesh Sonawat"));
    }
}
