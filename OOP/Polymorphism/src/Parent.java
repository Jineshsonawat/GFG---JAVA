public class Parent {

    String name = "Aman";
    String relation;

    void printname(){
        System.out.println(this.name);
    }

}

class Child extends Parent {

    String name = "Jinesh";

//    Polymorphism - Overriding
    @Override
    void printname() {
        System.out.println("Hello " + this.name);
    }

//    Polymorphism - Overloading
//    Means same function name with different parameters.

    public int add(int a, int b){
        return a + b ;
    }

    public int add(int a, int b, int c){
        return a + b + c;
    }
}
