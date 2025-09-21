
package mundo;

/**
 *
 * @author daniel
 */
public class Bucket {
    private Comparable[] elements;
    private int size;

    public Bucket(int capacity) {
        elements = new Comparable[capacity];
        size = 0;
    }

    public void add(Comparable element) {
        if (size < elements.length) {
            elements[size++] = element;
        }
    }

    public void sort() {
        // Usar insertion sort para ordenar el bucket
        for (int i = 1; i < size; i++) {
            for (int j = i; j > 0 && ArrayUtils.less(elements[j], elements[j - 1]); j--) {
                ArrayUtils.exch(elements, j, j - 1);
            }
        }
    }

    public Comparable[] getElements() {
        return elements;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
