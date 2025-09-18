package TestingAndComplexity;

public class IntSortSearch{

private static int numComps = 0;
 public static int getNumComps()
 {
    return numComps;
 }
public static int linearSearch(int[] array1, int target)
{
numComps = 0;
 for (int data = 0; data < array1.length; data++){
     numComps++;
 if (array1[data] == target){
    System.out.println("Num Comps = "+numComps);
    return data;
 }
 }
    System.out.println("Num Comps = "+numComps);
    return -1;
 }

private static int select(int[] a, int k)
{
 int smallestPos = k; 
    for (int j = k; j < a.length; j++)
 {
    numComps++;
     if (a[j] < a[smallestPos])
    smallestPos = j;
 }
    return smallestPos;
}
public static void selectionSort(int[] a){
 int pos; 
 int temp; 
 numComps = 0;

 for (int k = 0; k < a.length-1; k++)
 {
    pos = select(a, k);
    temp = a[k];
    a[k] = a[pos];
    a[pos] = temp;
 }
    System.out.println("Num Comps = "+numComps);
 }

public static int binarySearch(int[] array2, int target2)
 {
 int lowerLimit = 0;
 int upperLimit = array2.length-1;
 int middle = 0;
 numComps = 0;

 while (lowerLimit <= upperLimit)
 {
    numComps++;
    middle = (lowerLimit+upperLimit) / 2;
    if (array2[middle] == target2){
    System.out.println("Num Comps = "+numComps);
    return middle;
 }
if (array2[middle] < target2){
    lowerLimit = middle+1;
 }  
 else {
    upperLimit = middle-1;
 }
 }
    System.out.println("Num Comps = "+numComps);
    return -1;
 }
}
