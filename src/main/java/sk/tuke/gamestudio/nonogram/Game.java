package sk.tuke.gamestudio.nonogram;

import org.springframework.beans.factory.annotation.Autowired;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.ScoreServiceJPA;

import java.util.*;

public class Game {
    public int row;
    public int column;
    public int num;
    public int trying;
    public Field field;
    public Picture picture;
    public InputHandler inputHandler;
    public final Set<String> usedCoordinates = new HashSet<>();
    private ScoreService scoreService;
    int WinOrNo;
    String name;
    private int points;

    @Autowired
    public void setScoreService(ScoreService scoreService) {
        this.scoreService = scoreService;
    }
    public Game(){

    }

    public Game(int level, InputHandler inputHandler) {
        this.inputHandler = inputHandler;
        field = new Field();
        setupGame(level);
        playGame(level);
    }
    public void start(){
        ///show scores
        showScores();

        Scanner scanLevel = new Scanner(System.in);
        System.out.println("Hello! What is your name? ");
        String name = scanLevel.nextLine();

        this.name = name;

        System.out.print("Pick a level: \n1) Easy\n2) Medium\n3) Difficult\n(1, 2 or 3): ");
        int level = scanLevel.nextInt();

        InputHandler consoleInputHandler = new ConsoleInputHandler();

        Game game = new Game(level, consoleInputHandler);
    }
    private void showScores() {
        System.out.println("--Here are the best players--");
        List<Score> scores = scoreService.getTopScores("dots");
        for (int i = 0; i < 10 && i < scores.size(); i++) {
            System.out.println((i + 1) + ":" + scores.get(i));
        }
        System.out.println();
    }

    private void setupGame(int level) {
        trying = 3;
        if (level == 1) {
            row = 5;
            column = 5;
            num = 1;
        } else if (level == 2) {
            row = 10;
            column = 10;
            num = 2;
        } else if (level == 3) {
            row = 15;
            column = 15;
            num = 3;
        }
        field.generic(row, column, num, level, trying);
    }

    public void playGame(int level) {
        picture = new Picture();
        WinOrNo = 0;
        while (trying > 0) {
            System.out.println("Enter the y coordinate:");
            int x = getValidInput(1, row);
            System.out.println("Enter the x coordinate:");
            int y = getValidInput(1, column);

            String coordinateKey = x + ":" + y;
            if (usedCoordinates.contains(coordinateKey)) {
                System.out.println("You've already chosen this spot. Try again.");
                continue;
            }

            if (!updateGameStatus(x, y, level)) {
                trying--;
                System.out.println("Incorrect choice. Tries left: " + trying);
            }

            usedCoordinates.add(coordinateKey);
            field.generic(row, column, num, level, trying);

            //finish game
            if (WinOrNo == picture.oneSize(level)) {
                points = points+10;
                picture.YouWin(level);
                System.out.print("\n" +
                        "██╗░░░██╗░█████╗░██╗░░░██╗  ░██╗░░░░░░░██╗██╗███╗░░██╗\n" +
                        "╚██╗░██╔╝██╔══██╗██║░░░██║  ░██║░░██╗░░██║██║████╗░██║\n" +
                        "░╚████╔╝░██║░░██║██║░░░██║  ░╚██╗████╗██╔╝██║██╔██╗██║\n" +
                        "░░╚██╔╝░░██║░░██║██║░░░██║  ░░████╔═████║░██║██║╚████║\n" +
                        "░░░██║░░░╚█████╔╝╚██████╔╝  ░░╚██╔╝░╚██╔╝░██║██║░╚███║\n" +
                        "░░░╚═╝░░░░╚════╝░░╚═════╝░  ░░░╚═╝░░░╚═╝░░╚═╝╚═╝░░╚══╝");

                break;
            }

            if (trying <= 0) {
                System.out.println("\n" +
                        "░██████╗░░█████╗░███╗░░░███╗███████╗  ░█████╗░██╗░░░██╗███████╗██████╗░\n" +
                        "██╔════╝░██╔══██╗████╗░████║██╔════╝  ██╔══██╗██║░░░██║██╔════╝██╔══██╗\n" +
                        "██║░░██╗░███████║██╔████╔██║█████╗░░  ██║░░██║╚██╗░██╔╝█████╗░░██████╔╝\n" +
                        "██║░░╚██╗██╔══██║██║╚██╔╝██║██╔══╝░░  ██║░░██║░╚████╔╝░██╔══╝░░██╔══██╗\n" +
                        "╚██████╔╝██║░░██║██║░╚═╝░██║███████╗  ╚█████╔╝░░╚██╔╝░░███████╗██║░░██║\n" +
                        "░╚═════╝░╚═╝░░╚═╝╚═╝░░░░░╚═╝╚══════╝  ░╚════╝░░░░╚═╝░░░╚══════╝╚═╝░░╚═╝");
            }

        }
    }

    private int getValidInput(int min, int max) {
        int input;
        do {
            input = inputHandler.getNextInt();
            if (input < min || input > max) {
                System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
            }
        } while (input < min || input > max);
        return input;
    }

    private boolean updateGameStatus(int x, int y, int level) {
        int[][] currentPicture = getCurrentPicture(level);
        if (currentPicture[x - 1][y - 1] == 1) {
            field.massive[x][y] = 1; // Mark as chosen
            WinOrNo++;
            return true;
        }
        return false;
    }

    private int[][] getCurrentPicture(int level) {
        switch (level) {
            case 1:
                return picture.picture1;
            case 2:
                return picture.picture2;
            case 3:
                return picture.picture3;
            default:
                throw new IllegalStateException("Unexpected level: " + level);
        }
    }
}
