
package mundo;

/**
 *
 * @author daniel
 */
public class ArrayUtils {

    public static boolean less(Comparable v, Comparable w) {
        return v.compareTo(w) < 0;
    }

    public static void exch(Comparable[] a, int i, int j) {
        Comparable temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void show(Comparable[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static boolean isSorted(Comparable[] a) {
        for (int i = 1; i < a.length; i++) {
            if (less(a[i], a[i - 1])) return false;
        }
        return true;
    }

    public static Comparable findMin(Comparable[] a) {
        if (a.length == 0) return null;
        Comparable min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (less(a[i], min)) min = a[i];
        }
        return min;
    }

    public static Comparable findMax(Comparable[] a) {
        if (a.length == 0) return null;
        Comparable max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (less(max, a[i])) max = a[i];
        }
        return max;
    }

    public static String arrayToString(Comparable[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < a.length; i++) {
            sb.append(a[i]);
            if (i < a.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
