import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockUse {

    public static void main(String[] args) {

        ExecutorService es = Executors.newFixedThreadPool(3);

        Addition add = new Addition();
        Counter count = new Counter();

//      This is Synchronized as the method id thread safe
        for(int i=0; i< 5; i++) {
            es.execute(() -> {
                add.increment();
            });
        }

//        What if the method is not Thread safe then we have Lock class in Java
            Lock lock = new ReentrantLock();

        for(int i=0; i< 5; i++) {
            es.execute(() -> {

                lock.lock(); // will lock and thread use method one a time
                count.increment();
                lock.unlock(); // same as shutdown

            });
        }

        es.shutdown();
    }
}
