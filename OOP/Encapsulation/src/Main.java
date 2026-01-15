//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int a = 5;
        int b = 10;

        {
            int x = 1;
            int y = 2;

            System.out.println(x + y);
            System.out.println(a + b);
        }

//        System.out.println(x + y); - getting error as this is not accessible outside the block
        System.out.println(a + b);
    }

    /*
        -------a--------
[......[................].........]
 --------------b------------------

 So here a has all the things that b has as it is inside it but b does not have the things a has.
     */
}