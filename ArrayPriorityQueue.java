import java.util.Arrays;

/**
 * ArrayPriorityQueue.java - Final Project for COM212
 *
 * This class provides the Array PriorityQueue for the events and sorts them based on the time from most recent to last
 *
 */

public class ArrayPriorityQueue {
    private Events[] A;
    private int n;

    public ArrayPriorityQueue(int capacity) {
        A = new Events[capacity + 1]; // 1-based indexing
        n = 0;
    }

    /**
     * Inserts the event at the last position
     * @param e event to insert
     */
    public void insert(Events e) {
        if (n + 1 >= A.length) {
            A = Arrays.copyOf(A, A.length * 2);
        }
        A[++n] = e;
        int c = n, p = c / 2;
        while (p >= 1 && A[c].compareTo(A[p]) < 0) {
            swap(c, p);
            c = p;
            p = c / 2;
        }
    }

    /**
     * Swaps two different events
     * @param i event to swap
     * @param j event to swap
     */
    private void swap(int i, int j) {
        Events temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }


    /**
     * Gets all the elements and puts them into an array
     * @return the array of all the elements in the order
     */
    public Events[] toArray() {
        return Arrays.copyOfRange(A, 1, n + 1);
    }
}
