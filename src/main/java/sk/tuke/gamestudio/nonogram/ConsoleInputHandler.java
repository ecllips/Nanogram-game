package sk.tuke.gamestudio.nonogram;

import java.util.Scanner;

public class ConsoleInputHandler implements InputHandler {
    private final Scanner scanner;

    public ConsoleInputHandler() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public int getNextInt() {
        while (!scanner.hasNextInt()) {
            scanner.next(); // consume the non-integer input
            System.out.println("Please enter an integer.");
        }
        return scanner.nextInt();
    }
}
