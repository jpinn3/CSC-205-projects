package sortingsearching;

public class SortComparitor{

    public static void main(String args[]){
        int[] sizes = {128, 512, 2048, 8192};

        int runs = 2;

        for (int run = 1; run <= runs; run++){
            System.out.println("=== Run " + run + " ===\n");
            for(int size: sizes){
                Integer[] a new Integer[size];
                for(int k = 0; k < size; k++){
                    a[k] = (int) (Math.random() * 100000);
                }

                Integer b = new Integer[size];
                Integer c = new Integer[size];
                for (int k = 0; k < size; k++){
                    b[k] = a[k];
                }
                GenericSortingMethods sorter = new GenericSortingMethods();

                GenericSortingMethods.numComps = 0;
                sorter.mergeSort(a);
                int selComps = GenericSortingMethods.getNumComps();

                GenericSortingMethods.numComps = 0;
                sorter.quickSort(b);
                int insComps = GenericSortingMethods.getNumComps();


                System.out.println("Array size: " + size);
                System.out.println("  Selection Sort comparisons: " + selComps);
                System.out.println("  Insertion Sort comparisons: " + insComps);
                System.out.println("  Bubble Sort comparisons:    " + bubComps);
                System.out.println();
            }
        }
        System.out.println("Experiment complete. Copy the printed numbers into your lab tables.");
        
    }
}