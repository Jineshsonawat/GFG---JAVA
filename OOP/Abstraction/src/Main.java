import Interface.Chinese;
import Interface.Italian;
import Interface.Food;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        An abstract class can not be instantiated
//        Engine e = new Engine();

//        Abstraction
        Engine de = new DieselEngine();
        de.start();
        de.stop();

        Engine pe = new PetrolEngine();
        pe.start();
        pe.stop();

//        Interface
        Food food = new Chinese();
        food.categoryItem();
        food.price();
        food.isFoodGood();

        Food food1 = new Italian();
        food1.categoryItem();
        food1.price();



    } 
}