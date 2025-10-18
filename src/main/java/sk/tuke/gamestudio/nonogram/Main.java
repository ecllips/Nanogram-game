package sk.tuke.gamestudio.nonogram;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanLevel = new Scanner(System.in);
        System.out.println("Hello! What is your name? ");
        String name = scanLevel.nextLine();

        System.out.print("Pick a level: \n1) Easy\n2) Medium\n3) Difficult\n(1, 2 or 3): ");
        int level = scanLevel.nextInt();

        InputHandler consoleInputHandler = new ConsoleInputHandler();
        Game game = new Game(level, consoleInputHandler);
    }
}
