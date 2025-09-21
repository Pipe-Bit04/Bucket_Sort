
package mundo;

/**
 *
 * @author daniel
 */
public class BucketSort {

    public static void sort(Comparable[] a) {
        if (a.length == 0) return;

        // Encontrar min y max
        Comparable min = ArrayUtils.findMin(a);
        Comparable max = ArrayUtils.findMax(a);

        // Crear buckets
        int bucketCount = a.length;
        Bucket[] buckets = new Bucket[bucketCount];
        for (int i = 0; i < bucketCount; i++) {
            buckets[i] = new Bucket(a.length);
        }
 
        // Distribuir elementos en buckets
        distributeToBuckets(a, buckets, min, max, bucketCount);

        // Ordenar cada bucket
        for (int i = 0; i < bucketCount; i++) {
            if (buckets[i].size() > 0) {
                buckets[i].sort();
            }
        }

        // Concatenar buckets
        concatenateBuckets(a, buckets);
    }

    private static void distributeToBuckets(Comparable[] a, Bucket[] buckets, 
                                          Comparable min, Comparable max, int bucketCount) {
        for (int i = 0; i < a.length; i++) {
            int bucketIndex = getBucketIndex(a[i], min, max, bucketCount);
            buckets[bucketIndex].add(a[i]);
        }
    }

    private static int getBucketIndex(Comparable value, Comparable min, Comparable max, int bucketCount) {
        double minVal = ((Double) min).doubleValue();
        double maxVal = ((Double) max).doubleValue();
        double val = ((Double) value).doubleValue();
        
        double range = maxVal - minVal;
        if (range == 0) return 0;
        
        double position = (val - minVal) / range;
        int index = (int) (position * (bucketCount - 1));
        
        if (index < 0) return 0;
        if (index >= bucketCount) return bucketCount - 1;
        return index;
    }

    private static void concatenateBuckets(Comparable[] a, Bucket[] buckets) {
        int index = 0;
        for (int i = 0; i < buckets.length; i++) {
            Comparable[] bucketElements = buckets[i].getElements();
            int size = buckets[i].size();
            for (int j = 0; j < size; j++) {
                a[index++] = bucketElements[j];
            }
        }
    }
}
