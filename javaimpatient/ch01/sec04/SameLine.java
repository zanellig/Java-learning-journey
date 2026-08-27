package ch01.sec04;

import java.util.Scanner;

public class SameLine {
    void main() {
        // var in = new Scanner(System.in);
        // while (in.hasNext()) {
        // var input = in.next();
        // System.out.println(input);
        // // for some reason this never exits, I should read more to discover why
        // }
        // in.close();

        // this snippet detailed in the book doesn't seem to work
        // (next = in.next()) != -1;

        // String[] args = { "arg1", "arg2", "arg3" };

        // System.out.println(args.length);

        // int n = 0;
        // while (n < args.length) {
        // System.out.println("Current `n` " + n);
        // String arg = args[n++]; // this should assign the current `n`, then increment
        // System.out.println(arg);
        // }

        // int n2 = 0;
        // while (n2 < args.length) {
        // System.out.println("Current `n2` " + n2);
        // String arg = args[++n2]; // this should increment the current `n`, then
        // assign
        // // en efecto, causando un out-of-bounds read
        // System.out.println(arg);
        // }

        // some type conversions lose information
        // `long` to `float` or `double`
        // and `int` to `float`:
        float f = 123456789;
        System.out.println(f); // prints 1.2345679E8, the book says "Because a `float` only has about seven
                               // significant digits, `f` is actually `1.23456792E8`."

        // fractional part gets discarded entirely using casts
        double x = 3.75;
        int a = (int) x;
        System.out.println(a);

        // like in JS (or the other way around maybe lol) use Math.round() for the
        // nearest integer
        int nearestInt = (int) Math.round(x);
        System.out.println(nearestInt); // prints `4`

        int b = 1;
        char next = (char) ('J' + b);
        System.out.println(next);

        // for safe casts use
        long c = 3000000000L;
        int losslessInt = Math.toIntExact(c);
        System.out.println(losslessInt);
    }

    // old way
    // public static int main (String[] args) {
    // return 0;
    // }
}
