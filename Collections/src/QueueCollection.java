import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueCollection {

    public static void main(String[] args) {
        //    It is used when order matter (FIFO - Ticket booking)
        /*  PriorityQueue processes elements based on their priority rather than insertion order. It uses a priority heap for internal storage. Elements are ordered either by their natural ordering or by a custom Comparator provided at construction.
         */
        Queue<Integer> pq = new PriorityQueue<>();
//        Add in ascending order(Not sorted just the peek/smallest will come first) can provide comparator as argument.
        pq.add(3);
        pq.add(10);
        pq.add(7);
        pq.add(2);
        System.out.println("PriorityQueue " + pq);

        /* peek() → returns the smallest element (head).
         poll() → removes and returns the smallest element, then re-adjusts the heap.
         */

        System.out.println("PriorityQueue " +pq.peek());
        System.out.println("PriorityQueue " +pq.poll());
        System.out.println("PriorityQueue " +pq);


        /*Deque extends queue and allow insertion and removal from both end.
          ArrayDeque class implements a resizable, double-ended queue that allows insertion and removal from both ends. It has no capacity restrictions and grows automatically as needed.
          */

        Deque<Integer> da = new ArrayDeque<>();
        da.add(10);
        da.add(30);
        da.add(20);
        da.add(50);
        da.add(40);
//        Same order as it adds.
        System.out.println("ArrayDeque " + da);

        da.clear(); // clear the array.

        da.addFirst(2);
        da.addFirst(5);
        da.addLast(9);
        da.addLast(10);

        System.out.println("ArrayDeque " + da);
    }



}
