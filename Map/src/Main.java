import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Map<String, String> m = new HashMap<>();
//        If key is same it overrides the last value
        m.put("A1", "Jinesh");
        m.put("A1", "Vineet");
        m.put("A2", "Aman");
        m.put("A3", "Vineet");




        System.out.println("Map - " + m.get("A1") + ", " + m.get("A2"));
//        AS the key does mot exist, return Null.
        System.out.println("Map - " + m.get("A3"));
//        If the key has value return that else return the default value. it does not ass the value in Map.
        System.out.println("Map - " + m.getOrDefault("A3", "Jinesh"));
        System.out.println(m);
        }
    }
