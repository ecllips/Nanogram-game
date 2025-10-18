package sk.tuke.gamestudio.nonogram;

public class Field {
    public int levell;
    public Picture picturess;
    public int[][] massive = new int[16][16];

    public void generic(int row, int column, int num, int level, int trying){
        if(level > 0) {
            levell = level;
        }
        int l = 0;
        picturess = new Picture();

        if(trying >= 0) {
            System.out.println("YOUR ATTEMPTS  " + trying);
        }
//        }else{
//            System.out.println("\n" +
//                    "░██████╗░░█████╗░███╗░░░███╗███████╗  ░█████╗░██╗░░░██╗███████╗██████╗░\n" +
//                    "██╔════╝░██╔══██╗████╗░████║██╔════╝  ██╔══██╗██║░░░██║██╔════╝██╔══██╗\n" +
//                    "██║░░██╗░███████║██╔████╔██║█████╗░░  ██║░░██║╚██╗░██╔╝█████╗░░██████╔╝\n" +
//                    "██║░░╚██╗██╔══██║██║╚██╔╝██║██╔══╝░░  ██║░░██║░╚████╔╝░██╔══╝░░██╔══██╗\n" +
//                    "╚██████╔╝██║░░██║██║░╚═╝░██║███████╗  ╚█████╔╝░░╚██╔╝░░███████╗██║░░██║\n" +
//                    "░╚═════╝░╚═╝░░╚═╝╚═╝░░░░░╚═╝╚══════╝  ░╚════╝░░░░╚═╝░░░╚══════╝╚═╝░░╚═╝");
//        }
        if(trying >= 0) {
            if (level == 1) {
                for (int m = 0; m < picturess.sizeY(1); m++) {
                    System.out.print("          ");
                    for (int n = 0; n < picturess.sizeX(1); n++) {
                        if (picturess.picture1X[m][n] != 0) {
                            System.out.print(picturess.picture1X[m][n] + "     ");
                            if (picturess.picture1X[m][n] < 10) {
                                System.out.print(" ");
                            }
                        } else {
                            System.out.print("       ");
                        }
                    }
                    System.out.println();
                }
            } else if (level == 2) {
                for (int m = 0; m < picturess.sizeY(2); m++) {
                    System.out.print("          ");
                    for (int n = 0; n < picturess.sizeX(2); n++) {
                        if (picturess.picture2X[m][n] != 0) {
                            System.out.print(picturess.picture2X[m][n] + "     ");
                            if (picturess.picture2X[m][n] < 10) {
                                System.out.print(" ");
                            }
                        } else {
                            System.out.print("       ");
                        }
                    }
                    System.out.println();
                }
            } else if (level == 3) {
                for (int m = 0; m < picturess.sizeY(3); m++) {
                    System.out.print("          ");
                    for (int n = 0; n < picturess.sizeX(3); n++) {
                        if (picturess.picture3X[m][n] != 0) {
                            System.out.print(picturess.picture3X[m][n] + "     ");
                            if (picturess.picture3X[m][n] < 10) {
                                System.out.print(" ");
                            }
                        } else {
                            System.out.print("       ");
                        }
                    }
                    System.out.println();
                }
            }

            for (int i = 0; i < row + 1; i++) {
                for (int y = 0; y < column + 1; y++) {
                    if (i == 0) {
                        System.out.print("-------");
                    }
                    if (i != 0 && y != 0) {
                        System.out.print("|");
                        if (massive[i][y] == 0) {
                            System.out.print("\u001B[48;2;255;182;193m");
                        } else {
                            System.out.print("\u001B[48;2;48;5;207m");
                        }
                        System.out.print("   ");
                        System.out.print("\u001B[0m");
                        System.out.print("|");
                        System.out.print("  ");
                    } else if (i != 0) {
                        if (level == 1) {
                            for (int c = 0; c < 4; c++) {
                                if (picturess.picture1Y[l][c] != 0) {
                                    System.out.print(picturess.picture1Y[l][c] + " ");
                                    if (c == 3 && picturess.picture1Y[l][c] < 10) {
                                        System.out.print(" ");
                                    }
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            l++;
                        }
                        if (levell == 2) {
                            for (int c = 0; c < 4; c++) {
                                if (picturess.picture2Y[l][c] != 0) {
                                    System.out.print(picturess.picture2Y[l][c] + " ");
                                    if (c == 3 && picturess.picture2Y[l][c] < 10) {
                                        System.out.print(" ");
                                    }
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            l++;
                        }
                        if (level == 3) {
                            for (int c = 0; c < 4; c++) {
                                if (picturess.picture3Y[l][c] != 0) {
                                    System.out.print(picturess.picture3Y[l][c] + " ");
                                    if (c == 3 && picturess.picture3Y[l][c] < 10) {
                                        System.out.print(" ");
                                    }
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            l++;
                        }
                    }
                }
                System.out.print("\n");
                System.out.print("\n");
            }
        }
    }
}
