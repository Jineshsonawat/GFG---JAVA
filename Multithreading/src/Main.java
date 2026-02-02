//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
//    the call of start() function will call the run()
        t1.start();
/*
       If we call the run by object there is no longer the thread calls. as it will be run as Main thread.
       Start() has some extra code that make it multithreading
*/
        t1.run();

//     We can use Thread one more way called Runnable(FI) (Less code of making a class, create object and call)
        Thread t = new Thread(
                () -> System.out.println("Runnable way \n" + "Inside Thread - " + Thread.currentThread().getName()));
        t.start();
    }
}