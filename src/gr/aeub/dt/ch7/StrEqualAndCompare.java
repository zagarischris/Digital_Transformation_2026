package gr.aeub.dt.ch7;

public class StrEqualAndCompare {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";

        //using equals method for content comparison

        System.out.println("Equality:" + s1.equals(s2)); //true

        //using compare to method for lexicographical comparison
        System.out.println("Comparison:" + s1.compareTo(s2)); // >0 ,<0 ,0

        //ignoring case for comparison

        System.out.println("Equality (ignore case):" + s1.equalsIgnoreCase(s2)); // true
        System.out.println("Comparison (ignore case):" + s1.compareToIgnoreCase(s2)); //0

    }
}
