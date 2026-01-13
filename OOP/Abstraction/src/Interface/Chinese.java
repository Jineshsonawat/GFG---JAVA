package Interface;

// As we implement two interface and have same default function we are mandate to override the default function else gives error.
public class Chinese implements Food , Resaturant{

    @Override
    public void categoryItem() {
        System.out.println("Chinese Bhel, Chowmin, Momo");
    }

    @Override
    public void price() {
        System.out.println("200/100 Rs.");
    }

    @Override
    public void isFoodGood() {
//        we can use this way (Means using the Food interface method) or can write our won implementation.
//        using Food interface function
        Food.super.isFoodGood();
//        Own implementation
        System.out.println("Good Food.");
    }
}
