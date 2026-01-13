public class Test {

//    The variable is static we can call it by Test.name.
    static String name = "Jinu";
    String realName = "Jinesh";

//    can use static inside non-static
    public void callName(){
        System.out.println("Hi " + name);
    }

    public static void Name(){
        System.out.println("Hi " + name);
    }
//    we can do overloading in Static function
    public static void Name(String name){
        System.out.println("Hi " + Test.name);
    }

// Can not use non-static in static member

//    public static void callClassName(){
//        System.out.println("Hi" + realName);
//    }
}

class TestBlock extends Test{

//    It will run as the object of this class created
//    Preference of running the code(Object creation) - Static block -> Block -> constructor (does not depend on position in the code)

//   Second Preference, Runs first in block as this blocks is uppermost
    {
        System.out.println("Before static before constructor");
    }

//    First Preference , Runs first in static block as this blocks is uppermost the other
    static {
        System.out.println("Second Static Block Test");
    }

// Runs second in static block
    static {
        System.out.println("First Static Block Test");
    }

//    Third Preference
    TestBlock(){
        System.out.println("Constructor");
    }

//    Runs second in block
    {
        System.out.println("After constructor");
    }


//    Static function can not be annotated as override

//    @Override
//    public static void Name(){
//        System.out.println("Hi "+ name);
//    }

}