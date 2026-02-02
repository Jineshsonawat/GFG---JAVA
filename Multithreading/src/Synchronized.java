public class Synchronized {

        public static void main(String[] args) throws InterruptedException {
            Addition add = new Addition();

            Thread t1 = new Thread(() -> {
                for(int i =0; i < 10000; i++){
                    add.increment();
                }
            });

            Thread t2 = new Thread(() -> {
                for(int i =0; i < 10000; i++){
                    add.decrement();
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
            System.out.println(add.getCount());
        }
    }

class Addition{

    private int count = 0;

//    Whole method will lock
    synchronized void increment(){
        System.out.println(Thread.currentThread().getName() + "- " + this.count);
        this.count++;
    }

     void decrement(){
        System.out.println(Thread.currentThread().getName() + "- " + this.count);
//        Only the block code will lock
         synchronized(this) {
             this.count--;
         }
    }

    public int getCount() {
        return count;
    }
}
