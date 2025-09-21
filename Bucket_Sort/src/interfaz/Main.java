
package interfaz;

import mundo.ArrayUtils;
import mundo.Bucket;
import mundo.BucketSort;

/**
 *
 * @author daniel
 */
public class Main {

    public static void main(String[] args) {
        // Ejemplo principal
        System.out.println("---- Bucket Sort ----");
        
        Double[] array = {0.42, 0.32, 0.33, 0.52, 0.37, 0.47, 0.51};
        
        System.out.println("Array original:");
        ArrayUtils.show(array);
        
        // Ordenar el array
        BucketSort.sort(array);
        
        System.out.println("Array ordenado:");
        ArrayUtils.show(array);
        
        // Verificar ordenamiento
        System.out.println("Esta ordenado? " + ArrayUtils.isSorted(array));
        
        // Demostración paso a paso
        System.out.println("\n---- Demostracion paso a paso ----");
        demonstrateStepByStep();
    }

    private static void demonstrateStepByStep() {
        Double[] demoArray = {0.42, 0.32, 0.33, 0.52, 0.37, 0.47, 0.51};
        
        System.out.println("Paso 1 - Array inicial: " + ArrayUtils.arrayToString(demoArray));
        
        // Encontrar min y max
        Comparable min = ArrayUtils.findMin(demoArray);
        Comparable max = ArrayUtils.findMax(demoArray);
        System.out.println("Paso 2 - Minimo: " + min + ", Maximo: " + max);
        
        // Crear buckets
        int bucketCount = demoArray.length;
        Bucket[] buckets = new Bucket[bucketCount];
        for (int i = 0; i < bucketCount; i++) {
            buckets[i] = new Bucket(demoArray.length);
        }
        
        // Distribuir elementos
        for (int i = 0; i < demoArray.length; i++) {
            int bucketIndex = getBucketIndex(demoArray[i], min, max, bucketCount);
            buckets[bucketIndex].add(demoArray[i]);
        }
        
        System.out.println("Paso 3 - Distribucion en buckets:");
        for (int i = 0; i < buckets.length; i++) {
            if (!buckets[i].isEmpty()) {
                System.out.println("  Bucket " + i + ": " + buckets[i].toString());
            }
        }
        
        // Ordenar cada bucket
        System.out.println("Paso 4 - Ordenando cada bucket...");
        for (int i = 0; i < buckets.length; i++) {
            if (!buckets[i].isEmpty()) {
                buckets[i].sort();
                System.out.println("  Bucket " + i + " ordenado: " + buckets[i].toString());
            }
        }
        
        // Concatenar
        System.out.println("Paso 5 - Concatenando buckets...");
        int index = 0;
        for (int i = 0; i < buckets.length; i++) {
            if (!buckets[i].isEmpty()) {
                Comparable[] bucketElements = buckets[i].getElements();
                int size = buckets[i].size();
                for (int j = 0; j < size; j++) {
                    demoArray[index++] = (Double) bucketElements[j];
                }
            }
        }
        
        System.out.println("Paso 6 - Resultado final: " + ArrayUtils.arrayToString(demoArray));
        System.out.println("Esta ordenado? " + ArrayUtils.isSorted(demoArray));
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
}
