import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Pooling {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
//      This way we can provide the no. of thread in use at a time
        ExecutorService es = Executors.newFixedThreadPool(5);

        for(int i = 0; i < 10; i++){
//            with Execute function we can write the run() code and execute the threads that we create
//            .execute return null
//            If the exception comes, can not be handled. In submit we can as it return
            es.execute(() -> System.out.println("Running in " + Thread.currentThread().getName()));
        }

//        same as execute, but return Future.
//        es.submit(() -> System.out.println("Running in " + Thread.currentThread().getName()));

        Future<Integer> future = es.submit(() -> 2+3);
        System.out.println(future.get());

//        If we want to run different task for all threads
//        es.execute(() -> System.out.println("Running in 1" + Thread.currentThread().getName()));
//        es.execute(() -> System.out.println("Running in 2" + Thread.currentThread().getName()));
//        es.submit(() -> System.out.println("Running in 3" + Thread.currentThread().getName()));
//        es.execute(() -> System.out.println("Running in 4" + Thread.currentThread().getName()));

//
//       Need to stop the service else it will go on and wait for more task
        es.shutdown();

        System.out.println("Main Ends");
    }
}
