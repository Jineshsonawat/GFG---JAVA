import java.util.HashMap;
import java.util.Map;

public class HashMapExample {


    public static void main(String[] args) {
        Map<Object, Integer> m = new HashMap<>();

//        Here the index for 2 is same and the hashcode is same but equals return false so it attack both pairs at same index.
        Name a1 = new Name("Jinesh");
        Name a2 = new Name("Aman");
        Name a3 = new Name("Jaydeep");

        m.put(a1 , 40);
        m.put(a2 , 50);
        m.put(a3 , 60);

//        When we print the collided map, it gives all the value next to each other, does not print like attached value just it print next to each other.
//        Value prints according to index value
        System.out.println(m);


    }
}

class Name{
    String name;

    public Name(String name) {
        this.name = name;
    }

    @Override
    public int hashCode() {
        return (int) this.name.charAt(0);
    }

    @Override
    public boolean equals(Object obj) {
        return this.name.equals(obj);
    }

    @Override
    public String toString() {
        return this.name;
    }
}
