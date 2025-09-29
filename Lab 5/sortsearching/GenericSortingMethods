package sortsearching;

public class GenericSortingMethods {
    private static int numComps = 0;

    public static void swap(Comparable[] a, int i, int j) {
        Comparable temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public int select(Comparable[] a, int k) {
        int smallestPos = k;
        for (int j = k; j < a.length; j++) {
            numComps++;
            if (a[j].compareTo(a[smallestPos]) < 0) {
                smallestPos = j;
            }
        }
        return smallestPos;
    }

    public void selectionSort(Comparable[] a) {
        int pos;
        numComps = 0;
        for (int k = 0; k < a.length - 1; k++) {
            pos = select(a, k);
            swap(a, k, pos);
        }
        System.out.println("NumComps = " + numComps);
    }

    public void insertionSort(Comparable[] a) {
        numComps = 0;
        for (int k = 1; k < a.length; k++) {
            insert(a, a[k], k - 1);
        }
        System.out.println("NumComps = " + numComps);
    }

    public void insert(Comparable[] a, Comparable x, int end) {
        int k = end;
        boolean done = false;

        while ((k >= 0) && (!done)) {
            numComps++;
            if (a[k].compareTo(x) > 0) {
                a[k + 1] = a[k];
                k--;
            } else {
                done = true;
            }
        }
        a[k + 1] = x;
    }

    public static boolean pass(Comparable[] a, int end) {
        boolean didSwap = false;
        for (int k = 0; k < end; k++) {
            numComps++;
            if (a[k].compareTo(a[k + 1]) > 0) {
                swap(a, k, k + 1);
                didSwap = true;
            }
        }
        return didSwap;
    }

    public static void bubbleSort(Comparable[] a) {
        numComps = 0;
        boolean swapped = true;
        int passCount = 0;
        int end = a.length - 1;

        while ((passCount < a.length - 1) && swapped) {
            swapped = pass(a, end);
            passCount++;
            end--;
        }
        System.out.println("NumComps = " + numComps);
    }

    public static int getNumComps() {
        return numComps;
    }
}
