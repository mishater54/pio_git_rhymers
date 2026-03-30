package edu.kis.vh.nursery;

/**
 * class that counting out rhymer
 * has some variables like NUMBER_SIZE etc
 * countIn/ call check methods
 */
public class DefaultCountingOutRhymer {

    private static final int NUMBERS_SIZE = 12;
    private static final int DEFAULT_RETURN = -1;
    private static final int TOTAL_VALUE = -1;
    private final int[] numbers = new int[NUMBERS_SIZE];

    public static int getNumbersSize() {
        return NUMBERS_SIZE;
    }

    public int getTotal() {
        return total;
    }

    public int total = TOTAL_VALUE;

    public void countIn(int in) {
        if (!isFull()) numbers[++total] = in;
    }

    public boolean callCheck() {
        return total == TOTAL_VALUE;
    }

    public boolean isFull() {
        return total == NUMBERS_SIZE - 1;
    }

    protected int peekaboo() {
        if (callCheck()) return DEFAULT_RETURN;
        return numbers[total];
    }

    public int countOut() {
        if (callCheck()) return DEFAULT_RETURN;
        return numbers[total--];
    }

}
