package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.entity.User;
import sk.tuke.gamestudio.nonogram.Field;
import sk.tuke.gamestudio.service.GameStudioException;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.UserService;

import java.util.Date;
import java.util.stream.Collectors;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/nonogram")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class NonogramController {
    private final int numberOfLevels = 3;
    public int trying = 3;
    private User currentUser = null;

    @Autowired
    private UserService userService;
    @Autowired
    private ScoreService scoreService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            trying = 3;
            userService.registerUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (GameStudioException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Boolean> loginUser(@RequestParam String username, @RequestParam String password) {
        try {
            boolean authenticated = userService.authenticateUser(username, password);
            if (authenticated) {
                trying = 3;
                currentUser = userService.getUser(username);
            }
            return ResponseEntity.ok(authenticated);
        } catch (GameStudioException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
        }
    }

    @GetMapping("/currentUser")
    public ResponseEntity<User> getCurrentUser() {
        return ResponseEntity.ok(currentUser);
    }

    @GetMapping("/levels")
    public int getNumberOfLevels() {
        trying = 3;
        return numberOfLevels;
    }

    @GetMapping("/win")
    public ResponseEntity<WinResponse> handleWin(@RequestParam int levelNumber) {
        int points = trying * 10;
        saveScore(points);
        int[][] winPicture = getWinPicture(levelNumber);
        WinResponse response = new WinResponse(points, winPicture);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/keypress")
    public ResponseEntity<String> handleTileClick(@RequestParam int row, @RequestParam int column, @RequestParam int levelNumber) {
        if (levelNumber < 1 || levelNumber > numberOfLevels) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid level number");
        }

        int[][] currentPicture;
        switch (levelNumber) {
            case 1:
                currentPicture = picture1;
                break;
            case 2:
                currentPicture = picture2;
                break;
            case 3:
                currentPicture = picture3;
                break;
            default:
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Level not found");
        }

        int tileValue = currentPicture[row][column];
        if (tileValue == 1) {
            return ResponseEntity.ok("Correct");
        } else {
            trying--;
            if(trying <= 0){
                return ResponseEntity.ok("Loose");
            }else{
                return ResponseEntity.ok("Incorrect");
            }
        }
    }

    private void saveScore(int points) {
        if (currentUser != null) {
            Score score = new Score(currentUser.getUsername(), "Nonogram", points, new Date());
            scoreService.addScore(score);
        }
    }

    @GetMapping("/level/{levelNumber}")
    public ResponseEntity<GameField> getGameField(@PathVariable int levelNumber) {
        if (levelNumber < 1 || levelNumber > numberOfLevels) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        int rows, columns;

        List<List<Integer>> puzzle = new ArrayList<>();
        switch (levelNumber) {
            case 1:
                rows = 5;
                columns = 5;
                for (int i = 0; i < rows; i++) {
                    List<Integer> row = new ArrayList<>();
                    for (int j = 0; j < columns; j++) {
                        row.add(picture1[i][j]);
                    }
                    puzzle.add(row);
                }
                break;
            case 2:
                rows = 10;
                columns = 10;
                for (int i = 0; i < rows; i++) {
                    List<Integer> row = new ArrayList<>();
                    for (int j = 0; j < columns; j++) {
                        row.add(picture2[i][j]);
                    }
                    puzzle.add(row);
                }
                break;
            case 3:
                rows = 15;
                columns = 15;
                for (int i = 0; i < rows; i++) {
                    List<Integer> row = new ArrayList<>();
                    for (int j = 0; j < columns; j++) {
                        row.add(picture3[i][j]);
                    }
                    puzzle.add(row);
                }
                break;
            default:
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        // Create a new instance of Field and generate the game field
        Field field = new Field();
        field.generic(rows, columns, levelNumber, levelNumber, 3);

        // Access the hint arrays directly based on the level number
        int[][] rowHints;
        int[][] colHints;
        switch (levelNumber) {
            case 1:
                rowHints = picture1Y;
                colHints = picture1X;
                break;
            case 2:
                rowHints = picture2Y;
                colHints = picture2X;
                break;
            case 3:
                rowHints = picture3Y;
                colHints = picture3X;
                break;
            default:
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        GameField gameField = new GameField(puzzle, convertToIntegerList(rowHints),convertToIntegerList(colHints));

        return ResponseEntity.ok().body(gameField);
    }

    private int[][] getWinPicture(int levelNumber) {
        return switch (levelNumber) {
            case 1 -> picture1Win;
            case 2 -> picture2Win;
            case 3 -> picture3Win;
            default -> throw new IllegalArgumentException("Invalid level number");
        };
    }

    int[][] picture1 = {
            {1,1,1,1,0},
            {0,1,1,1,1},
            {1,1,0,1,0},
            {1,1,1,1,1},
            {1,1,1,1,0}
    };
    int[][] picture1Win = {
            {2,2,2,2,6},
            {4,2,3,3,3},
            {2,2,7,3,7},
            {2,2,3,3,3},
            {2,2,5,5,6}
    };
    int[][] picture2 = {
            {1,1,1,1,1,1,1,1,1,1},
            {1,1,1,0,0,0,0,1,1,1},
            {1,1,0,1,0,0,1,0,1,1},
            {1,0,0,1,0,0,1,0,0,1},
            {1,0,0,0,0,0,0,0,0,1},
            {1,0,1,0,0,0,0,1,0,1},
            {1,0,0,1,1,1,1,0,0,1},
            {1,1,0,0,1,1,0,0,1,1},
            {1,1,1,0,0,0,0,1,1,1},
            {1,1,1,1,1,1,1,1,1,1}
    };
    int[][] picture2Win = {
            {0,0,0,0,0,0,0,0,0,0},
            {0,0,0,3,3,3,3,0,0,0},
            {0,0,3,4,3,3,4,3,0,0},
            {0,3,3,4,3,3,4,3,3,0},
            {0,3,3,3,3,3,3,3,3,0},
            {0,3,4,3,3,3,3,4,3,0},
            {0,3,3,4,4,4,4,3,3,0},
            {0,0,3,3,2,2,3,3,0,0},
            {0,0,0,3,3,3,3,0,0,0},
            {0,0,0,0,0,0,0,0,0,0}
    };

    int[][] picture3 = {
            {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
            {0,0,1,1,1,1,0,0,0,1,1,1,1,0,0},
            {0,1,1,0,0,1,1,0,1,1,1,1,1,1,0},
            {1,1,0,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,1,0,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,1,0,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,1,0,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
            {0,1,1,1,1,1,1,1,1,1,1,1,1,1,0},
            {0,0,1,1,1,1,1,1,1,1,1,1,1,0,0},
            {0,0,0,1,1,1,1,1,1,1,1,1,0,0,0},
            {0,0,0,0,1,1,1,1,1,1,1,0,0,0,0},
            {0,0,0,0,0,1,1,1,1,1,0,0,0,0,0},
            {0,0,0,0,0,0,1,1,1,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,1,0,0,0,0,0,0,0},
    };
    int[][] picture3Win = {
            {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
            {0,0,2,2,2,2,0,0,0,2,2,2,2,0,0},
            {0,2,2,0,0,2,2,0,2,2,2,2,2,2,0},
            {2,2,0,2,2,2,2,2,2,2,2,2,2,2,2},
            {2,2,0,2,2,2,2,2,2,2,2,2,2,2,2},
            {2,2,0,2,2,2,2,2,2,2,2,2,2,2,2},
            {2,2,0,2,2,2,2,2,2,2,2,2,2,2,2},
            {2,2,2,2,2,2,2,2,2,2,2,2,2,2,2},
            {0,2,2,2,2,2,2,2,2,2,2,2,2,2,0},
            {0,0,2,2,2,2,2,2,2,2,2,2,2,0,0},
            {0,0,0,2,2,2,2,2,2,2,2,2,0,0,0},
            {0,0,0,0,2,2,2,2,2,2,2,0,0,0,0},
            {0,0,0,0,0,2,2,2,2,2,0,0,0,0,0},
            {0,0,0,0,0,0,2,2,2,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,2,0,0,0,0,0,0,0},
    };


    int[][] picture1X = {
            {1,3},
            {5},
            {2,2},
            {5},
            {1,1}
    };
    int[][] picture1Y = {
            {4},
            {4},
            {2,1},
            {5},
            {4}
    };
    int[][] picture2X = {
            {10},
            {3,3},
            {2,1,2},
            {1,2,1,1},
            {1,2,1},
            {1,2,1},
            {1,2,1,1},
            {2,1,2},
            {3,3},
            {10}
    };
    int[][] picture2Y = {
            {10},
            {3,3},
            {2,1,1,2},
            {1,1,1,1},
            {1,1},
            {1,1,1,1},
            {1,4,1},
            {2,2,2},
            {3,3},
            {10}
    };
    int[][] picture3X = {
            {1,2,6},
            {2,2,7},
            {2,12},
            {2,10},
            {9,1},
            {2,1,3,1},
            {13},
            {1,2,2},
            {1,2},
            {9},
            {2,10},
            {4,1,1,6},
            {5,1,7},
            {2,1,7},
            {1,6}
    };
    int[][] picture3Y = {
            {6,2},
            {6,4},
            {1,1,4},
            {9,2},
            {4,1,1},
            {1,3,2,3},
            {1,6,2,2},
            {6,3,1},
            {7,2,2},
            {4,9},
            {4,9},
            {4,1,6},
            {4,1,6},
            {3,6},
            {1,2,5}
    };

    // Helper method to convert 2D integer arrays to List of List of Integer
    private List<List<Integer>> convertToIntegerList(int[][] array) {
        List<List<Integer>> list = new ArrayList<>();
        for (int[] row : array) {
            List<Integer> rowList = Arrays.stream(row).boxed().collect(Collectors.toList());
            list.add(rowList);
        }
        return list;
    }


    public record GameField(List<List<Integer>> puzzle, List<List<Integer>> rowHints, List<List<Integer>> colHints) {}
    public record WinResponse(int points, int[][] winPicture) {}
}

