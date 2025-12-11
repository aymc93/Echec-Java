package Echec;

public class Plateau {

    public static final String ANSI_WHITE_BACKGROUND = "\u001b[47m";
    public static final String ANSI_BLACK_BACKGROUND = "\u001b[40m";
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_BLUE_BACKGROUND = "\u001B[44m";
    public static final String ANSI_PURPLE_BACKGROUND = "\u001B[45m";
    public static final String ANSI_CYAN_BACKGROUND = "\u001B[46m";
    public static final String ANSI_WHITE = "\u001B[37m";
    public static final String ANSI_GREEN_BACKGROUND = "\u001B[42m";

    public static String[][] piece=//Tableau qui affiche les pièces
            {
                    {" ♜"," ♞"," ♝"," ♛"," ♚"," ♝"," ♞"," ♜",},
                    {" ♟"," ♟"," ♟"," ♟"," ♟"," ♟"," ♟"," ♟",},
                    {"   ","  ","   ","   ","  ","  ","   ","   ",},
                    {"   ","  ","   ","   ","  ","  ","   ","   ",},
                    {"   ","  ","   ","   ","  ","  ","   ","   ",},
                    {"   ","  ","   ","   ","  ","  ","   ","   ",},
                    {" ♙"," ♙"," ♙"," ♙"," ♙"," ♙"," ♙"," ♙",},
                    {" ♖"," ♘"," ♗"," ♕"," ♔"," ♗"," ♘"," ♖",},
            };

    public static int[][] plateau=//Tableau permettant de créer la structure du plateau ainsi que de fixer dle background
            {
                    {81,82,83,84,85,86,87,88},
                    {71,72,73,74,75,76,77,78},
                    {61,62,63,64,65,66,67,68},
                    {51,52,53,54,55,56,57,58},
                    {41,42,43,44,45,46,47,48},
                    {31,32,33,34,35,36,37,38},
                    {21,22,23,24,25,26,27,28},
                    {11,12,13,14,15,16,17,18},
            };


    public static void afficherEchiquier() { //Permet d'afficher l'échiquier
        char colonne = '1';
        char ligne = 'a';
        for (int i = 0; i < 2; i++) {

            if (i == 0) {
                System.out.print("   ");
                for (int j = 0; j < 8; j++) {
                    System.out.print(ligne +"   ");
                    ligne++;
                }
                System.out.println("    \t");
            } else {

                for (int j = 0; j < 8; j++) {
                    System.out.print(colonne + " ");
                    colonne++;

                    for (int k = 0; k < plateau.length; k++) {
                        if (j % 2 == 0) {
                            if (plateau[j][k] % 2 == 1) {
                                System.out.print(ANSI_PURPLE_BACKGROUND  + ANSI_BLACK+ piece[j][k] + " " + ANSI_RESET);
                            } else {
                                System.out.print(ANSI_CYAN_BACKGROUND + ANSI_BLACK+ piece[j][k] + " " + ANSI_RESET);
                            }
                        } else {
                            if (plateau[j][k] % 2 == 0) {
                                System.out.print(ANSI_PURPLE_BACKGROUND  + ANSI_BLACK+ piece[j][k] + " " + ANSI_RESET);
                            } else {
                                System.out.print(ANSI_CYAN_BACKGROUND  + ANSI_BLACK+ piece[j][k] + " " + ANSI_RESET);
                            }
                        }

                    }
                    System.out.print("\n");
                }
            }
        }
    }
}

