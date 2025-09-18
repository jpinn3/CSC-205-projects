package TestingAndComplexity; 

public class IntSortSearchTester extends IntSortSearch{

public static void main(String [] args){
    linearSearchTester();
}

public static void linearSearchTester(){
    int caseNo = 1;
    int[] a;;
    int t;
    int expected;
    int actual;

    a = new int[] {7};
    t = 7;
    expected = 0;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    a = new int[] {6};
    t = 7;
    expected = 0;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    a = new int[] {5, 10};
    t = 10;
    expected = 1;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    a = new int[] {5, 10};
    t = 7;
    expected = 1;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    a = new int[] {5, 10, 20};
    t = 5;
    expected = 0;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    a = new int[] {5, 10, 20};
    t = 20;
    expected = 2;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    a = new int[] {5, 10, 20};
    t = 10;
    expected = 1;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    a = new int[] {5, 10, 20};
    t = 13;
    expected = 0;
    actual = IntSortSearch.linearSearch(a, t);
    System.out.println("Case No: " + caseNo);
    caseNo++;
    System.out.println((actual == expected ? "Pass" : "Fail"));

    

}
public static void binarySearchTester(){

}
public static void sortTester(){

    }
}