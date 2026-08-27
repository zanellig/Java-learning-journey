package ch01.sec04;

public class Null {
    void main() {
        String nullString = null;
        // throws a `null pointer exception` but the linter only warns it?
        // Null pointer access: The variable nullString can only be null at this
        // location `Java(536871363)`
        nullString.chars();
    }
}
