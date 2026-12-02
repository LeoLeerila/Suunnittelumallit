package A20;

import java.util.Iterator;

public class FibonacciSequence implements Sequence{
    private int[] previousNumbers = new int[3];
    @Override
    public Iterator<Integer> iterator() {
        return new FibonacciIterator(this, 7);
    }
    
    public Integer createFibonacciNumber() {
        previousNumbers[2] = previousNumbers[0] + previousNumbers[1];
        previousNumbers[0] = previousNumbers[1];
        if (previousNumbers[2] == 0) {
            previousNumbers[2] = 1;
        }
        previousNumbers[1] = previousNumbers[2];
        return previousNumbers[2];
    }
}
