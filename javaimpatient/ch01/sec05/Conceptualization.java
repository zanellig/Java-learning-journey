package ch01.sec05;

public class Conceptualization {
    void main() {
        char codeUnit = 'A';
        String graphemeCluster = "🇦🇷"; // "A sequence of Unicode code points that yields a single perceived symbol [...]"

        System.out.println(graphemeCluster.codePointCount(0, graphemeCluster.length())); // prints `2` code points
        // length is 4 though, is it composed of 4 chars?

        // let's find out
        char one, two, three, four;
        one = graphemeCluster.charAt(0);
        two = graphemeCluster.charAt(1);
        three = graphemeCluster.charAt(2);
        four = graphemeCluster.charAt(3);
        System.out.println(one); // -> ?
        System.out.println(two); // -> ?
        System.out.println(three); // -> ?
        System.out.println(four); // -> ?
        // okay, wth?
        // TODO: research ts

        // los `?` SON el resultado: cada char es medio code point (un surrogate suelto)
        // y un surrogate suelto no es un caracter imprimible.
        System.out.printf("%04X %04X %04X %04X%n", (int) one, (int) two, (int) three, (int) four); // -> D83C DDE6 D83C DDF7
        // D83C+DDE6 = par surrogate de U+1F1E6 🇦
        // D83C+DDF7 = par surrogate de U+1F1F7 🇷
        // high surrogates: D800-DBFF | low surrogates: DC00-DFFF

        // after research
        // `String.length()` counts the **UTF-16 code units** (`char`s)
        // La bandera argentina consiste de dos **símbolos** Unicode:
        // 🇦 U+1F1E6 REGIONAL INDICATOR SYMBOL LETTER A
        // 🇷 U+1F1F7 REGIONAL INDICATOR SYMBOL LETTER R
        // Como dice el libro:
        //
        // "All “classic” Unicode characters are encoded with a single 16-bit value.
        // Those beyond U+FFFF become pairs of 16-bit values taken from a special region
        // of the code space called “surrogate characters.”"

        // En otras palabras: un `char` == un `code unit UTF-16`, no necesariamente "un
        // caracter"

        // convertir un code point a un symbol
        var symbol = new String(Character.toChars(0x1F1F7));
        // or simpler:
        var symbol2 = Character.toString(0x1F1F7);
        System.out.println(symbol2);

        // si quiero construir la bandera:
        String arg = Character.toString(0x1F1E6) + Character.toString(0x1F1F7);
        System.out.println(arg);
    }
}
