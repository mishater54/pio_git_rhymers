package edu.kis.vh.nursery;

public class DefaultCountingOutRhymer {

    public static final int total_value = -1;
    public static final int numbers_size = 12;
    public static final int total_full_value = 11;

    private final int[] numbers = new int[numbers_size];

    public int total = total_value;

    public void countIn(int in) {
        if (!isFull()) numbers[++total] = in;
    }

    public boolean callCheck() {
        return total == total_value;
    }

    public boolean isFull() {
        return total == total_full_value;
    }

    protected int peekaboo() {
        if (callCheck()) return -1;
        return numbers[total];
    }

    public int countOut() {
        if (callCheck()) return -1;
        return numbers[total--];
    }

}
