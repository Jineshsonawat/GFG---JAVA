public class Demo {

    public static void main(String[] args) throws InterruptedException {

        MyThread1 t1 = new MyThread1("Thread 1");
        MyThread1 t2 = new MyThread1("Thread 2");

        t1.start();

//    Join function will make the main thread wait to complete the t1 thread their execution after that it will run
//    If we have more thread then we can use join on that thread also. We can arrange join as we want to finish the thread first. Try comment or make join up and down and see how it works.
        t1.join();
        t2.start();
        t2.join();

//     this will start execute a soon as it starts execute t1 or other methods if present.
        System.out.println("Main Thread ends");
    }
}
