package util;

import java.util.NoSuchElementException;
import java.util.Scanner;

public final class ConsoleInput {
    private ConsoleInput() {}

    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readLine(String prompt) {
        if (prompt != null && !prompt.isEmpty()) {
            System.out.print(prompt);
        }

        try {
            return SCANNER.nextLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }

    public static int readInt(String prompt) {
        while (true) {
            String s = readLine(prompt).trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }
}

