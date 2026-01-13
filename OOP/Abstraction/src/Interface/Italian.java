package Interface;

// we create different class as we need to use this class in different package
// we can implement more interfaces together.
//As e extends the parent(It is Inherited), Implements are not inherited.
public class Italian implements Food{

    @Override
    public void categoryItem() {
        System.out.println("Pizza, Sandwich");
    }

    @Override
    public void price() {
        System.out.println("200/300 Rs.");
    }
}
