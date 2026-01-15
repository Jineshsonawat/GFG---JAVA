//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Child c = new Child(); // we create an object of child in this case the parent constructor is also called
//        Every time we create an object the constructor will call and first parent constructor run and then child.

        c.setName("Jinesh");
//      Using the function of parent as it is his child.
//        c.printName();
//      We can also write our own printName Function in child. Always use the lower hierarchy function
        c.printName();

//        We can also use Parent Child names and make an Object.
//        Child c1 = new Parent(); - Error as Constructors are not inherited from parent to child
        Parent c1 = new Child();
        c1.setName("Aman");
        c1.printName();
        System.out.println(c1.relation);
//        c1.callChild(); - we can not call child data

        /*It seems that function calling is done by right hand side and variable call is done by left hand side in OBJECT because
      Function are Dynamic Binding (Determined at runtime)
      Variables are Static Binding (at compile time)
      */


    }
}