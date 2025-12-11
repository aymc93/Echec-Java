package Interactionpiece;

import Echec.Plateau;

import static Interactionpiece.Mouvementpiece.*;
import static Interactionpiece.Mouvementpiece.Roi;

public class ConditiondeFin {


    public static boolean peutAttaquer(int ligneD, int colonneD, int ligneRoi, int colonneRoi, String[][] piece) {

        String pieceCourante = piece[ligneD][colonneD]; // Vérif si une pièce donnée peut attaquer la case du roi

        if (pieceCourante.equals(" ♖") || pieceCourante.equals(" ♜")) {
            return VerifTour(ligneD, colonneD, ligneRoi, colonneRoi, piece);
        }

        else if (pieceCourante.equals(" ♕") || pieceCourante.equals(" ♛")) {
            return VerifReine(ligneD, colonneD, ligneRoi, colonneRoi, piece);
        }

        else if (pieceCourante.equals(" ♗") || pieceCourante.equals(" ♝")) {
            return VerifFou(ligneD, colonneD, ligneRoi, colonneRoi, piece);
        }

        else if (pieceCourante.equals(" ♘") || pieceCourante.equals(" ♞")) {
            return Cavalier(ligneD, colonneD, ligneRoi, colonneRoi);
        }

        else if (pieceCourante.equals(" ♙") || pieceCourante.equals(" ♟")) {
            return PionBlanc(ligneD, colonneD, ligneRoi, colonneRoi,piece) || PionNoir(ligneD, colonneD, ligneRoi, colonneRoi,piece);
        }

        else if (pieceCourante.equals(" ♔") || pieceCourante.equals(" ♚")) {
            return Roi(ligneD, colonneD, ligneRoi, colonneRoi);
        }

        return false;
    }



    public static boolean Fin(String[][] piece) {
        boolean roiB=false,roiN=false;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (piece[i][j].charAt(1)== '♚' ) {
                    roiN= true;
                }
                if (piece[i][j].charAt(1)== '♔'){
                    roiB= true;
                }
            }
        }
        if (roiB && roiN) {
            return false;
        }
        else {
            return true;
        }
    }

    public static boolean Gagnant(String[][] piece, char R) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (piece[i][j].charAt(1)== R ) {
                    return true;
                }
            }
        }
        return false;
    }




    /*
    public static boolean Echec(String[][] piece, boolean roiBlanc, int roiLigne, int roiColonne) {

        String roi = roiBlanc ? "♔" : "♚";    //if true= blanc if false = noir     expression ternaire


                    String roi;
                    if (roiBlanc) {
                        roi = "♔";
                    } else {
                        roi = "♚";
                    }



        if (roiBlanc) //pions
        { // Pions noirs qui attaquent
            if (roiLigne + 1 <= 7 && roiColonne - 1 >= 0 && piece[roiLigne - 1][roiColonne - 1].equals(" ♟"))
                return true;
            if (roiLigne + 1 <= 7 && roiColonne + 1 <= 7 && piece[roiLigne - 1][roiColonne + 1].equals(" ♟"))
                return true;
        } else { // Pions blancs qui attaquent
            if (roiLigne - 1 >= 0 && roiColonne - 1 >= 0 && piece[roiLigne + 1][roiColonne - 1].equals(" ♙"))
                return true;
            if (roiLigne - 1 >= 0 && roiColonne + 1 <= 7 && piece[roiLigne + 1][roiColonne + 1].equals(" ♙"))
                return true;
        }


        int[][] mouvementsCavalier = {
                {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
                {1, -2}, {1, 2}, {2, -1}, {2, 1}
        };
        for (int[] mouvement : mouvementsCavalier) {
            int ligne = roiLigne + mouvement[0];
            int colonne = roiColonne + mouvement[1];
            if (ligne >= 0 && ligne < 8 && colonne >= 0 && colonne < 8) {
                if (piece[ligne][colonne].equals(roiBlanc ? " ♞" : " ♘")) return true;
            }
        }

        int[][] directionsTour = {
                {0, 1}, {1, 0}, {0, -1}, {-1, 0} // Droite, bas, gauche, haut
        };
        for (int[] direction : directionsTour) {
            int ligne = roiLigne, colonne = roiColonne;
            while (true) {
                ligne += direction[0];
                colonne += direction[1];
                if (ligne < 0 || ligne > 8 || colonne < 0 || colonne > 8) break;
                if (!piece[ligne][colonne].equals("  ")) {
                    if (piece[ligne][colonne].equals(roiBlanc ? " ♜" : " ♖") ||
                            piece[ligne][colonne].equals(roiBlanc ? " ♛" : " ♕")) {
                        return true;
                    } else break; // Bloqué par une autre pièce
                }
            }
        }


        // Vérif les attaques des fous et de la reine (en diagonale)
        int[][] directionsFou = {
                {1, 1}, {1, -1}, {-1, 1}, {-1, -1} // Diagonales
        };
        for (int[] direction : directionsFou) {
            int ligne = roiLigne, colonne = roiColonne;
            while (true) {
                ligne += direction[0];
                colonne += direction[1];
                if (ligne < 0 || ligne > 8 || colonne < 0 || colonne > 8) break;
                if (!piece[ligne][colonne].equals("  ")) {
                    if (piece[ligne][colonne].equals(roiBlanc ? " ♝" : " ♗") ||
                            piece[ligne][colonne].equals(roiBlanc ? " ♛" : " ♕")) {
                        return true;
                    } else break; // Bloqué par une autre pièce
                }
            }
        }

        return false;
    }
    public static boolean EchecEtMat(boolean roiBlanc) {

        int roiLigne = 0, roiColonne = 0;      // Trouve la position du roi
        String roi = roiBlanc ? "♔" : "♚";

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (Plateau.piece[i][j].equals(roi)) {
                    roiLigne = i;
                    roiColonne = j;
                    break;
                }
            }
        }



        // Vérifier si le roi est en échec
        if (Echec(Plateau.piece, roiBlanc, roiLigne, roiColonne)) {

            // Vérifier si le roi peut s'échapper
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i == 0 && j == 0) continue;


                    int ligneF = roiLigne + i;
                    int colonneF = roiColonne + j;

                    if (ligneF >= 0 && ligneF < 8 && colonneF >= 0 && colonneF < 8) {
                        String caseDestination = Plateau.piece[ligneF][colonneF];

                        if (caseDestination.equals("  ") ||
                                (roiBlanc && !caseDestination.contains("♚")) || (!roiBlanc && !caseDestination.contains("♔"))) {


                            String temp = Plateau.piece[ligneF][colonneF];  // Déplacer temporairement le roi
                            Plateau.piece[ligneF][colonneF] = Plateau.piece[roiLigne][roiColonne];
                            Plateau.piece[roiLigne][roiColonne] = "  ";

                            // Vérifsi le roi reste en échec après le déplacement
                            boolean roiEnEchec = Echec(Plateau.piece, roiBlanc, ligneF, colonneF);

                            // Restaurer la position originale
                            Plateau.piece[roiLigne][roiColonne] = Plateau.piece[ligneF][colonneF];
                            Plateau.piece[ligneF][colonneF] = temp;

                            if (!roiEnEchec) {
                                return false; // Le roi peut s'échapper
                            }
                        }
                    }
                }
            }



            // Vérifier si une pièce alliée peut protéger le roi
            for (int ligne = 0; ligne < 8; ligne++) {
                for (int colonne = 0; colonne < 8; colonne++) {
                    String pieceCourante = Plateau.piece[ligne][colonne];

                    // Vérifier si c'est une pièce alliée
                    if ((roiBlanc && pieceCourante.contains("♙♖♘♗♕♔")) || (!roiBlanc && pieceCourante.contains("♟♜♞♝♛♚"))) {

                        // Tester tous les déplacements possibles de cette pièce
                        for (int i = -1; i <= 1; i++) {
                            for (int j = -1; j <= 1; j++) {
                                if (i == 0 && j == 0) continue;

                                int ligneF = ligne + i;
                                int colonneF = colonne + j;

                                if (ligneF >= 0 && ligneF < 8 && colonneF >= 0 && colonneF < 8) {
                                    String temp = Plateau.piece[ligneF][colonneF];
                                    Plateau.piece[ligneF][colonneF] = pieceCourante;
                                    Plateau.piece[ligne][colonne] = "  ";

                                    boolean roiEnEchec = Echec(Plateau.piece, roiBlanc, roiLigne, roiColonne);

                                    // Restaurer la position originale
                                    Plateau.piece[ligne][colonne] = pieceCourante;
                                    Plateau.piece[ligneF][colonneF] = temp;

                                    if (!roiEnEchec) {
                                        return false; // Une pièce peut protéger le roi
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Si aucune des conditions ci-dessus n'est remplie, c'est un échec et mat
            return true;
        }

        // Le roi n'est pas en échec, donc pas d'échec et mat
        return false;
    }


     */




}