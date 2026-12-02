package A20;

import java.util.Iterator;

public class FibonacciIterator implements Iterator<Integer>{
    FibonacciSequence fibonacciSequence;
    private int setSize;

    public FibonacciIterator(FibonacciSequence fibonacciSequence, int setSize) {
        this.fibonacciSequence = fibonacciSequence;
        this.setSize = setSize;
    }
    public FibonacciIterator(FibonacciSequence fibonacciSequence) {
        this.fibonacciSequence = fibonacciSequence;
        this.setSize = -1;
    }
    @Override
    public boolean hasNext() {
        boolean next = false;
        if (setSize > 0) {
            next = true;
            setSize--;
        } else if (setSize < 0) {
            next = true;
        }
        return next;
    }

    @Override
    public Integer next() {
        return fibonacciSequence.createFibonacciNumber();
    }
    
}
