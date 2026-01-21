//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//      Directly use the abstract method implementation by Lambda without class creation
        Task a = () -> {
            System.out.println("Lambda Used for FI");
        };

//        We can use arguments in the brackets () , As single args no need to write '()' also if we directly have the return statement no need to write return and Curly Brackets
//        Task b = A -> A + 6;
//        Task c = (A + B) -> A + B;

        a.doSomething();
    }
}