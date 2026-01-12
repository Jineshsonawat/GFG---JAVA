public class Parent {

    String name;
    String relation = "Parent";

    void printName(){
        System.out.println(this.name);
    }
    Parent(){
        System.out.println("Parent Constructor");
    }

    public void setName(String name) {
        this.name = name;
    }

}

class Child extends Parent{

//    One child can have only one Parent, Can not have multiple parents. Because of have Ambiguity issue.

    String relation = "Child";
    Child(){
        System.out.println("Child Constructor");
    }
    @Override
    void printName() {
        System.out.println("Hello " + this.name);
    }

    void callChild(){
        System.out.println("Child Function");
    }
}
