public class MyThread extends Thread{

    @Override
    public void run() {
        System.out.println("Inside Thread - " + Thread.currentThread().getName());
    }
}
