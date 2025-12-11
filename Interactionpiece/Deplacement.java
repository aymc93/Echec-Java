package Interactionpiece;

import Echec.Jeu;
import Echec.Plateau;

import java.util.Scanner;

import static Echec.Plateau.piece;

public class Deplacement {


    public static void Promotion(int ligneF, int colonneF) {
        Scanner sc = new Scanner(System.in);
        int Promo = 0;
        String Choix= "1. Promotion en Tour\n" +
                "2. Promotion en Cavalier\n" +
                "3. Promotion en Fou\n" +
                "4. Promotion en Reine\n" +
                "Indiquez votre choix : ";
        if (ligneF==0 && Plateau.piece[0][colonneF].charAt(1)=='♙'){//Promotion Blanche

            do {
                System.out.print(Choix);
                Promo = sc.nextInt();
                switch (Promo) {
                    case 1:
                        Plateau.piece[0][colonneF] = " ♖";
                        break;
                    case 2:
                        Plateau.piece[0][colonneF] = " ♘";
                        break;
                    case 3:
                        Plateau.piece[0][colonneF] = " ♗";
                        break;
                    case 4:
                        Plateau.piece[0][colonneF] = " ♕";
                        break;
                    default:
                        System.out.println("Veuillez saisir un choix correcte");
                        break;
                }

            } while (Plateau.piece[0][colonneF].charAt(1)=='♙');

        }
        else if (ligneF==7 && Plateau.piece[7][colonneF].charAt(1)=='♟') {//Promotion Noir

                do {
                    System.out.print(Choix);
                    Promo = sc.nextInt();
                    switch (Promo) {
                        case 1:
                            Plateau.piece[7][colonneF] = " ♜";
                            break;
                        case 2:
                            Plateau.piece[7][colonneF] = " ♞";
                            break;
                        case 3:
                            Plateau.piece[7][colonneF] = " ♝";
                            break;
                        case 4:
                            Plateau.piece[7][colonneF] = " ♛";
                            break;
                        default:
                            System.out.println("Veuillez saisir un choix correcte");
                            break;
                    }

                }while (Plateau.piece[7][colonneF].charAt(1)== '♟');

        }
    }

    /*
    public static boolean GrandRoque(){//Uniquement si le roi et la tour n'a pas bougé et que le roi n'est pas en échec
        if (Plateau.piece[0][0].charAt(1)=='♜'){//Noir
            if (Plateau.piece[0][4].charAt(1)=='♚'){
                if (Plateau.piece[0][3].charAt(1)==' ' && Plateau.piece[0][2].charAt(1)==' ' && Plateau.piece[0][1].charAt(1)==' ') { //Et que chaque case ne soit pas en échec
                    Plateau.piece[0][2] = " ♚";
                    Plateau.piece[0][3] = " ♜";
                    Plateau.piece[0][0] = "  ";
                    Plateau.piece[0][4] = "  ";
                    return true;
                }
            }
        }
        else if(Plateau.piece[7][0].charAt(1)=='♖'){//Blanc
            if (Plateau.piece[7][4].charAt(1)=='♔'){
                if (Plateau.piece[7][3].charAt(1)==' ' && Plateau.piece[7][2].charAt(1)==' ' && Plateau.piece[7][1].charAt(1)==' ') {
                    Plateau.piece[7][2] = " ♔";
                    Plateau.piece[7][3] = " ♖";
                    Plateau.piece[7][0] = "  ";
                    Plateau.piece[7][4] = "  ";
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean PetitRoque(){
        if (Plateau.piece[0][7].charAt(1)=='♜') {
            if (Plateau.piece[0][4].charAt(1)=='♚') {
                if (Plateau.piece[0][5].charAt(1) == ' ' && Plateau.piece[0][6].charAt(1) == ' ') {
                    Plateau.piece[0][6] = " ♚";
                    Plateau.piece[0][5] = " ♜";
                    Plateau.piece[0][7] = "  ";
                    Plateau.piece[0][4] = "  ";
                    return true;
                }
            }
        }
        else if (Plateau.piece[7][7].charAt(1)=='♖') {
            if (Plateau.piece[7][4].charAt(1)=='♔') {
                if (Plateau.piece[7][5].charAt(1)==' ' && Plateau.piece[7][6].charAt(1)==' ') {
                    Plateau.piece[7][6] = " ♔";
                    Plateau.piece[7][5] = " ♖";
                    Plateau.piece[7][7] = "  ";
                    Plateau.piece[7][4] = "  ";
                    return true;
                }
            }
        }
        return false;
    }
     */



    public static boolean prisePionBlanc(int ligneD, int colonneD, int ligneF, int colonneF,String[][] piece){
        //Blanc
        if (ligneD == 3 && ligneF==2) {//PriseEnPassant
            if (colonneD==0){
                if ( piece[3][1].charAt(1)=='♟' && colonneF==1  ) {
                    piece[ligneD][colonneF] = "  "; //Vide la case du Pion
                    return true;
                }
            } else if (colonneD==7) {
                if ( (piece[3][6].charAt(1)=='♟') && colonneF==6 ) {
                    piece[ligneD][colonneF] = "   "; //Vide la case du Pion
                    return true;
                }
            }
            else {
                if (  (ligneF==ligneD-1 && (colonneF==colonneD-1 || colonneF==colonneD+1) && (piece[3][colonneD-1].charAt(1)=='♟') || piece[3][colonneD + 1].charAt(1)=='♟') ) {
                    if (colonneF==1 || colonneF==5 || colonneF==4){//Condition pour permettre de garder le plateau aligné
                        piece[ligneD][colonneF] = "  "; // Vider la case de départ
                        return true;
                    }
                    else {
                        piece[ligneD][colonneF] = "   ";
                        return true;
                    }
                }
            }
        }
        else {//PriseNormal
            // Capture diagonale
            if ( (Math.abs(colonneF - colonneD)) == 1 && ligneF == ligneD - 1 && !Jeu.selectionBlanc(ligneF,colonneF)) {
                return true;
            }
            else if ( colonneD==0 && colonneF==1 && ligneF == ligneD - 1 && !Jeu.selectionBlanc(ligneF,colonneF)){
                return true;
            }
            else if( colonneD==1 && colonneF==0 && ligneF == ligneD - 1 && !Jeu.selectionBlanc(ligneF,colonneF)) {
                return true;
            }
        }
        return false;
    }
    public static boolean prisePionNoir(int ligneD, int colonneD, int ligneF, int colonneF,String[][] piece){
            if (ligneD==4 && ligneF==5){//PriseEnPassant
                if (colonneD==0){
                    if ( piece[4][1].charAt(1)=='♙' && colonneF==1  ) {
                        piece[ligneD][colonneF] = "  "; //Vide la case du Pion
                        return true;
                    }
                }
                else if (colonneD==7) {
                    if ( (piece[4][6].charAt(1)=='♙') && colonneF==6 ) {
                        piece[ligneD][colonneF] = "   "; //Vide la case du Pion
                        return true;
                    }
                }
                else {
                    if ( (piece[4][colonneD-1].charAt(1)=='♙') || piece[4][colonneD + 1].charAt(1)=='♙'  && (ligneF==ligneD+1 && (colonneF==colonneD-1 || colonneF==colonneD+1) ) ) {
                        if (colonneF==1 || colonneF==5 ){//Condition pour permettre de garder le plateau aligné
                            piece[ligneD][colonneF] = "  "; // Vider la case de départ
                            return true;
                        }
                        else {
                            piece[ligneD][colonneF] = "   ";
                            return true;
                        }
                    }
                }
            }
            else {
                // Capture diagonale
                if ( (Math.abs(colonneF - colonneD)) == 1 && ligneF == ligneD + 1 && !Jeu.selectionNoir(ligneF,colonneF) ) {
                    return true;
                }
                else if ( colonneD==0 && colonneF==1 && ligneF == ligneD + 1 && !Jeu.selectionNoir(ligneF,colonneF)){
                    return true;
                }
                else if( colonneD==1 && colonneF==0 && ligneF == ligneD + 1 && !Jeu.selectionNoir(ligneF,colonneF)) {
                    return true;
                }
            }
        return false;
    }

}

