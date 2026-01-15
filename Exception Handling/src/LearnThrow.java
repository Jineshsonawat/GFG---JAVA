import java.io.File;
import java.io.FileNotFoundException;

public class LearnThrow {

    public void result(boolean a)  {
        if(!a){
//            If we do not pass anything here then e.getMessage() will give null.
            throw new JineshException();
        }
    }
}

class LearnThrows {
    //    Use throws here or use try catch block.
    //   We can throw Multiple Exception in one go.
    public void fileFound(String a) throws FileNotFoundException, ArithmeticException //No use Just showing
     {
        if (a.equals("No") || a.isEmpty()) {
            throw new FileNotFoundException("Where is the file?");
        }
    }
}
