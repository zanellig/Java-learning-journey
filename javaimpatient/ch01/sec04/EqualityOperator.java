package ch01.sec04;

public class EqualityOperator {
    void main() {
        String a = "hello!";
        String b = "hello";
        String c = a.substring(0, 5);

        // this compares places in memory I think
        if (b == c)
            System.out.println("b is the same as c");

        if (b.equals(c))
            System.out.println("b strictly equals c");
    }
}
