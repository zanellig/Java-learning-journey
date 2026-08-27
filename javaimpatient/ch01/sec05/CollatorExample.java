package ch01.sec05;

import java.text.Collator;
import java.util.Locale;

public class CollatorExample {
    void main() {
        var collator = Collator.getInstance(Locale.ENGLISH);
        System.out.println(collator.compare("Holá", "Holapa")); // -1 (`first` comes before `second`)

        System.out.println("Holá".compareTo("Holapa")); // 128 caracteres de distancia en Unicode desde `a` hasta `p` o
                                                        // `a`?
    }
}
