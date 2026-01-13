// here we extend it as Runtime so we do not need to use throws in LearnThrow if we use Exception then we need to use the word throws as it can compile time exception

public class JineshException extends RuntimeException{

    public JineshException(){
        System.out.println("You Failed!");
    }

}
