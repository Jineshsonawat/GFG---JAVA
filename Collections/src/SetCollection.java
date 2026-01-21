import java.util.*;

public class SetCollection {
    public static void main(String[] args) {

//      Set interface represents an unordered collection that stores only unique elements (no duplicates).

    /*
    Hashset - HashSet class implements a hash table and stores elements based on their hash codes. It does not guarantee insertion order and allows one null element.
    */
        Set<String> hs = new HashSet<>();
        hs.add("Geeks");
        hs.add("For");
        hs.add("Geeks");
        hs.add("Is");
        hs.add("Very helpful");

        // Traversing elements
        Iterator<String> itr = hs.iterator();
        while (itr.hasNext()) {
            System.out.println("Hashset - " + itr.next());
        }

        /*
        LinkedHashSet  - The difference is that this uses a doubly linked list to store the data and retains the ordering of the elements.
         */

        Set<String> sl = new LinkedHashSet<>();
        sl.add("Geeks");
        sl.add("For");
        sl.add("Geeks");
        sl.add("Is");
        sl.add("Very helpful");

        // Traversing elements
        for (String s : sl) {
            System.out.println("LinkedHashset - " + s);
        }

        /*
        SortedSet Interface - Extends Set and maintains elements in sorted order.
        TreeSet - TreeSet uses a self-balancing tree (Red-Black Tree) to store elements in sorted order. It maintains natural ordering or uses a custom Comparator if provided during creation. Ordering must be consistent with equals to ensure proper Set behavior.
        */

        SortedSet<String> sst = new TreeSet<>();
        sst.add("Geeks");
        sst.add("Is");
        sst.add("For");
        sst.add("Geeks");
        sst.add("Very helpful");

        for (String t : sst){
            System.out.println("TreeSet - " + t);
        }


}

}
