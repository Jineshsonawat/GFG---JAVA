public class MyThread1 extends Thread {

    private final String name;

    public MyThread1(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for(int i =0; i < 5; i++){
            try {
                Thread.sleep(500);
                System.out.println(this.name + ":" + i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
