package Interface;

public interface Food {
//     Final/static are by default in interface for variables
     int value = 5;


//    no need of public and abstract as it is by default
//     Can use static(will have body) but not final
     void categoryItem();// These are called virtual functions(without body)

     void price();

//  We can use default in interface to write the function body and can override or use as it is where we implement the interface
    default void isFoodGood(){
         System.out.println("Good");
    }
}

interface Resaturant{

    default void isFoodGood(){
        System.out.println("Bad");
    }
}

