public abstract class Engine {

//    If we want that if every child needs to implement their own parent inherited function then make them ABSTRACT, and it will become compulsory to implement.
//    we can create normal functions here also variables.
    String name = "Engine";

    public final void engineFunc(){
        System.out.println("Start the working");
    }

//    Private/static and abstract do not o hand in hand(can not use together)
//    Private can not be inherited
    public abstract void start();
//    abstract function do not have body
    public abstract void stop();
}

// we can not use access modifier in a class where the file name is different
class DieselEngine extends Engine {

//    As the function is Final, Can not be overridden
//    public void engineFunc(){
//        System.out.println("Start the working");
//    }

    @Override
    public void start() {
        System.out.println("Starts Diesel Engine");
    }

    @Override
    public void stop() {
        System.out.println("Stop Diesel Engine");
    }
}

class PetrolEngine extends Engine {

    @Override
    public void start() {
        System.out.println("Starts Petrol Engine");
    }

    @Override
    public void stop() {
        System.out.println("Stop Petrol Engine");
    }
}
