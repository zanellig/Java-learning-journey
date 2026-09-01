package ch01.sec05;

import java.util.Scanner;

public class CLITest {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("> Enter '/quit' or '/exit' to quit the program.");
        while (true) {
            System.out.print("> ");
            var nl = sc.nextLine();
            if (nl.equals("/quit") || nl.equals("/exit")) {
                break;
            }
            var resolved = Matcher.resolve(nl);
            System.out.println("> " + resolved);
            // TODO: research how to intercept signals to terminate
        }
    }
}

class Matcher {
    public static String resolve(String command) {
        return switch (command) {
            case "hello" -> "world";
            case "world" -> "hello";
            default -> "Unrecognized command \"" + command + "\"";
        };
    }
}