package sortingsearching;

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
            if (a[j].compareTo(a[smallestPos]) < 0)
                smallestPos = j;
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
        while ((passCount < a.length - 1) && (swapped)) {
            swapped = pass(a, end);
            passCount++;
            end--;
        }
        System.out.println("NumComps = " + numComps);
    }

    public static void quickSort(Comparable[] a) {
        numComps = 0;
        quickSort(a, 0, a.length - 1);
        System.out.println("NumComps = " + numComps);
    }

    public static void quickSort(Comparable[] a, int first, int last) {
        if (first < last) {
            int pivotIndex = partition(a, first, last);
            quickSort(a, first, pivotIndex - 1);
            quickSort(a, pivotIndex + 1, last);
        }
    }

    private static int partition(Comparable[] a, int first, int last) {
        Comparable pivot = a[first];
        int up = first;
        int down = last;
        do {
            while ((up < last) && (pivot.compareTo(a[up]) >= 0)) {
                numComps++;
                up++;
            }
            while (pivot.compareTo(a[down]) < 0) {
                numComps++;
                down--;
            }
            if (up < down)
                swap(a, up, down);
        } while (up < down);
        swap(a, first, down);
        return down;
    }

    public int linSearch(Comparable[] a, Comparable x) {
        numComps = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i].compareTo(x) == 0) return i;
            numComps++;
        }
        return -1;
    }

    public int binSearch(Comparable[] a, Comparable x) {
        int h = a.length - 1;
        int l = 0;
        int mid = 0;
        numComps = 0;
        while (l <= h) {
            mid = (l + h) / 2;
            numComps++;
            if (x.compareTo(a[mid]) == 0) return mid;
            else if (x.compareTo(a[mid]) > 0) l = mid + 1;
            else h = mid - 1;
        }
        return -1;
    }

    public void merge(Comparable[] a, int start1, int start2, int end2) {
        int c1 = start1;
        int c2 = start2;
        int sortedCounter = 0;
        Object[] b = new Object[end2 - start1 + 1];
        while (c1 < start2 && c2 <= end2) {
            if (a[c1].compareTo(a[c2]) < 0) {
                b[sortedCounter] = a[c1];
                sortedCounter++;
                c1++;
                numComps++;
            } else if (a[c1].compareTo(a[c2]) > 0) {
                b[sortedCounter] = a[c2];
                sortedCounter++;
                c2++;
                numComps++;
            } else {
                b[sortedCounter] = a[c1];
                sortedCounter++;
                b[sortedCounter] = a[c2];
                sortedCounter++;
                c1++;
                c2++;
            }
        }
        while (c1 < start2) {
            b[sortedCounter] = a[c1];
            sortedCounter++;
            c1++;
        }
        while (c2 <= end2) {
            b[sortedCounter] = a[c2];
            sortedCounter++;
            c2++;
        }
        for (int k = start1; k <= end2; k++) {
            a[k] = (Comparable) b[k - start1];
        }
    }

    public void mergeSort(Comparable[] a) {
        numComps = 0;
        mergeSort(a, 0, a.length - 1);
        System.out.println("NumComps = " + numComps);
    }

    public void mergeSort(Comparable[] a, int start, int end) {
        int len = end - start + 1;
        int half = len / 2;
        if (len > 1) {
            mergeSort(a, start, start + half - 1);
            mergeSort(a, start + half, end);
            merge(a, start, start + half, end);
        }
    }

    public static int getNumComps() {
        return numComps;
    }
}
