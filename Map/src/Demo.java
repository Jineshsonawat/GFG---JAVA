import java.sql.SQLOutput;

public class Demo {

    public static void main(String[] args) {
//        2 strings with same value has same Hashcode
        String a1 = "Jinesh";
        String a2 = "Jinesh";

        System.out.println(a1.hashCode());
        System.out.println(a2.hashCode());

//        Here for every object the Hashcode is different even the data is same.
        checkReference cr = new checkReference("Jinesh");
        checkReference cr1 = new checkReference("Jinesh");

        System.out.println(cr.hashCode());
        System.out.println(cr1.hashCode());

//        It checks the reference  not the hashcode.
        System.out.println(a1.equals(a2));
        System.out.println(cr.equals(cr1));
    }


}

class checkReference{
    String name;

    public checkReference(String name){
        this.name = name;
    }
}
