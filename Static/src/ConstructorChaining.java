public class ConstructorChaining {

    String name;
    int value;

    ConstructorChaining(int value){
        this.value = value;
    }

    ConstructorChaining(String name){
        this.name = name;
    }

    ConstructorChaining(String name, int value){
        // this.value = value; // this work is also done in first constructor we can write this as
        //Also this has to be the first statement of the function.
        this(value);
        this.name = name;

//        only on explicit constructor allowed in other constructor
//        this(name);
    }
}
