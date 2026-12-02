package A20;

import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        FibonacciSequence fs = new FibonacciSequence();

        Iterator iterator = fs.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
