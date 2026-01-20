import java.util.*;

public class ListCollection {

    public static void main(String[] args) {

        //    ArrayList
        ArrayList<Integer> al = new ArrayList<>();
        for(int i = 1; i <= 5; i++){
            al.add(i);
        }
        System.out.println("ArrayList " + al);

        al.remove(3);
        System.out.println("ArrayList " + al);

        System.out.println("ArrayList " + al.get(2));

//        Linked List
//        Each node contains data and a reference to the next (and optionally previous) node, forming a chain of elements linked by pointers.
//        When we have an array, and we do not add/remove element means same size use LinkedList. Always give most optimum structure (Data should not be read heavy) Search operation is expensive
        LinkedList<Integer> ll = new LinkedList<>();
        for(int i = 1; i <= 5; i++){
            ll.add(i);
        }
        System.out.println("LinkedList " + ll);

        ll.remove(3);
        System.out.println("LinkedList " + ll);

        System.out.println("LinkedList " + ll.get(2));

//        Vector - same as arrayList but with synchronized methods for thread safety. it is useful in multithreaded environments
        Vector<Integer> v = new Vector<>();
//        All methods are same.

//        Stack - Stack class implements the LIFO (last-in-first-out) data structure. It supports core operations like push() and pop(), along with peek(), empty(), and search(). Stack is a subclass of Vector and inherits its properties.

        Stack<String> stack = new Stack<String>();
        stack.push("Geeks");
        stack.push("For");
        stack.push("Geeks");
        stack.push("......");

        // Iterator for the stack
        Iterator<String> itr = stack.iterator();

        // Printing the stack
        while (itr.hasNext()) {
            System.out.print(itr.next() + " ");
        }

        System.out.println();

        stack.pop();

        // Iterator for the stack
        itr = stack.iterator();

        // Printing the stack
        while (itr.hasNext()) {
            System.out.print(itr.next() + " ");
        }



    }

}
