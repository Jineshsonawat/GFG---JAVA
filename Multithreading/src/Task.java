public class Task {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for(int i =0; i < 100000; i++){
                counter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i =0; i < 100000; i++){
                counter.increment();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

/*      If the program runs the output should be 6000 but every time its less
        or equal due to RACE Condition(Read in Notes ).
        Depends on machine and other parameters, but somewhere it will mess the data.
 */
        System.out.println(counter.getCount());
    }
}


class Counter{

    private int count = 0;

    void increment(){
        System.out.println(Thread.currentThread().getName() + "- " + this.count);
        this.count++;
    }

    public int getCount() {
        return count;
    }
}
