import java.io.FileNotFoundException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Way of taking input
        Scanner sc = new Scanner(System.in);

        System.out.println("Do you have the file");
        String file = sc.nextLine();

        System.out.println("Do you pass?");
        boolean pass = sc.nextBoolean();

        System.out.println("Enter an Integer");
        int a = sc.nextInt();

        System.out.println("Enter an Integer");
        int b = sc.nextInt();

//        This will give exception
        try{
//          Throws
            LearnThrows lts = new LearnThrows();
            lts.fileFound(file);

//          Throw
            LearnThrow lt = new LearnThrow();
            lt.result(pass);

            try{
                System.out.println("Answer - " + a/b); // doubtful code
//           if we catch the exception here though the last finally block will execute
            }catch(ArithmeticException e){
                System.out.println(e.getMessage() + " Not Possible");
            }finally{ // this finally will not execute if there is an Exception before try block.
                System.out.println("Finish 1");
            }

//       We can use more exception together rather to use more catch by using pipe symbol
        }catch(FileNotFoundException | ArithmeticException e){
            System.out.println(e.getMessage()); //output when exception occurred
        }catch(JineshException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("Finish 2");// Will execute whether we get Exception or not
        }

    }
}