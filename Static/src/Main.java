//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        STATIC

//        Can call with className as it is static member
        System.out.println(Test.name);
        Test.Name();

//      Here we initialize the object of class 2 times but static block will only run once.
        TestBlock tb = new TestBlock();
        TestBlock tb1 = new TestBlock();

//        static is class level initialization
//        static {
//            System.out.println("one");
//        }

//        Non-static member need to be called from object.
//        System.out.println(Test.realName);

//        ConstructorChaining

        ConstructorChaining cc = new ConstructorChaining("Jinesh", 5);
        System.out.println(cc.name + "," + cc.value);
        }
}
