package Echec;
import Interactionpiece.ConditiondeFin;
import Interactionpiece.Deplacement;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;
import static Echec.Plateau.piece;

public class Jeu {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";

    public static void Partie1V1() {
        Scanner sc = new Scanner(System.in);
        String coordornee;
        int Ldep, Cdep, Lfin, Cfin;
        boolean Mouvement, fin= false;

        System.out.println(ANSI_BLUE + "Joueur 1 joue les blancs et le joueur 2 les noirs !" + ANSI_RESET);
        System.out.print("Joueur 1 ");
        String PseudoJ1 = pseudo();
        System.out.print("Joueur 2 : ");
        String PseudoJ2 = pseudo();
        System.out.print("\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n");
        int TourJoueur = 0;
        System.out.println("Les blancs commencent");

        do {
        //blanc = 0    et     noir = 1
            if (Roll() == 1) { // Changement de tour entre les blanc et les noir
                Plateau.afficherEchiquier();
                if (TourJoueur == 0) {
                    System.out.println("C'est au blanc de jouer " +
                            "\n" + ANSI_CYAN +
                            "C'est le tour de " + PseudoJ1 + " de jouer" + ANSI_RESET);
                    do {

                        do {
                            System.out.print(ANSI_BLUE + "Choisir une case contenant une pièce de la couleur blanche (colone + ligne) : " + ANSI_RESET);
                            coordornee = ChoixPosition();
                            Ldep = coordornee.charAt(1)-'1';
                            Cdep = coordornee.charAt(0)-'a';
                            if (!selectionBlanc(Ldep,Cdep)){
                                System.out.println(ANSI_RED + "Veuillez choisir une case contenant une de couleur blanche" + ANSI_RESET);
                            }
                        } while ( !selectionBlanc(Ldep,Cdep) );  //verif si case se trouve dans le tableau dans tableau

                        do {
                            System.out.print(ANSI_BLUE + "Choisir une case où vous voulez déplacer votre pièce (colonne + ligne) : " + ANSI_RESET);
                            coordornee = ChoixPosition();
                            Lfin = coordornee.charAt(1)-'1';
                            Cfin = coordornee.charAt(0)-'a';

                        } while ( selectionBlanc(Lfin,Cfin) ); //Oblige que la case d'arrivé ne soit pas un pion allié

                        Mouvement = déplacementBlanc(Ldep,Cdep,Lfin,Cfin,Plateau.piece);
                        // Ajouter ici le déplacement de la pièce, si cela est impossible, empêche le coup et redemande les saisies
                    } while (Cdep == Cfin && Ldep == Lfin || !Mouvement); //Ajouter une condition boolean pour si le déplacement est possible

                }
                else {
                    System.out.println("C'est au noir de jouer " +
                            "\n" + ANSI_CYAN +
                            "C'est le tour de " + PseudoJ2 + " de jouer" + ANSI_RESET);
                    do {

                        do {
                            System.out.print(ANSI_BLUE + "Choisir une case contenant une pièce de couleur noire (colone + ligne) : " + ANSI_RESET);
                            coordornee = ChoixPosition();
                            Ldep = coordornee.charAt(1)-'1';
                            Cdep = coordornee.charAt(0)-'a';
                            if (!selectionNoir(Ldep,Cdep)){
                                System.out.println(ANSI_RED + "Veuillez choisir une case contenant une de couleur noir" + ANSI_RESET);
                            }
                        } while (!selectionNoir(Ldep,Cdep) );  //verif si case se trouve dans le tableau dans tableau

                        do {
                            System.out.print(ANSI_BLUE + "Choisir une case où vous voulez déplacer votre pièce (colonne + ligne) : " + ANSI_RESET);
                            coordornee = ChoixPosition();
                            Lfin = coordornee.charAt(1)-'1';
                            Cfin = coordornee.charAt(0)-'a';

                        } while (selectionNoir(Lfin,Cfin) ); //Oblige que la case d'arrivé ne soit pas un pion allié

                        Mouvement = déplacementNoir(Ldep,Cdep,Lfin,Cfin,Plateau.piece);

                    } while (Cdep == Cfin && Ldep == Lfin || !Mouvement); //Ajouter une condition boolean pour si le déplacement est possible

                }

                // Déplacer la pièce
                piece[Lfin][Cfin] = piece[Ldep][Cdep]; // Déplacer la pièce à la nouvelle position
                if (Cdep==1 || Cdep==5){//Condition pour permettre de garder le plateau aligné
                    piece[Ldep][Cdep] = "  "; // Vider la case de départ
                }
                else {
                    piece[Ldep][Cdep] = "   ";
                }
                Deplacement.Promotion(Lfin,Cfin);
                System.out.println(ANSI_GREEN + "Déplacement effectué !" + ANSI_RESET +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n" +"\n");

            }

            if (TourJoueur == 0) {
                TourJoueur = 1;
            }
            else {
                TourJoueur = 0;
            }
            System.out.println("Changement de tour");
            if (ConditiondeFin.Fin(piece)){
                fin=true;
                if (ConditiondeFin.Gagnant(piece,'♚')){
                    System.out.println("Les Noirs l'emportent");
                }
                else{
                    System.out.println("Les Blancs l'emportent");
                }
            }

        } while (!fin);
        System.out.println(ANSI_RESET + "FIN DE LA PARTIE !!!!");

    }


    public static int Roll() {
        int roll;
        int jouer = 0;
        roll = (int) (Math.random() * 21);
        System.out.println(ANSI_BLUE + "Le dé est lancée !" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "Résultat du dé : " + ANSI_RESET + roll);
        if (roll > 10) {
            System.out.println(ANSI_GREEN + "Vous pouvez jouer !" + ANSI_RESET);
            jouer = 1;
        } else {
            System.out.println(ANSI_RED + "Vous ne pouvez pas jouer !" + ANSI_RESET +"\n" +"\n" +"\n");
            jouer = 0;
        }
        return jouer;
    }

    public static String ChoixPosition() {
        Scanner scanner = new Scanner(System.in);
        String choixposition;
        do {
            choixposition = scanner.nextLine().toLowerCase();
        } while (choixposition.length() != 2 || choixposition.charAt(0) < 'a' || choixposition.charAt(0) >'h' || choixposition.charAt(1)< '1' || choixposition.charAt(1)>'8');
        return choixposition;
    }

    public static boolean selectionBlanc(int ligne, int colonne){
        boolean couleurB=false;
        switch (piece[ligne][colonne].charAt(1)) {
            case '♙':
                couleurB=true;
                break;
            case '♖':
                couleurB=true;
                break;
            case '♘':
                couleurB=true;
                break;
            case '♗':
                couleurB=true;
                break;
            case '♕':
                couleurB=true;
                break;
            case '♔':
                couleurB=true;
                break;
            default:
                break;
        }
        return couleurB;
    }
    public static boolean selectionNoir(int ligne, int colonne) {
        boolean couleurN=false;
        switch (piece[ligne][colonne].charAt(1)) {
            case '♟':
                couleurN=true;
                break;
            case '♜':
                couleurN=true;
                break;
            case '♞':
                couleurN=true;
                break;
            case '♝':
                couleurN=true;
                break;
            case '♛':
                couleurN=true;
                break;
            case '♚':
                couleurN=true;
                break;
            default:
                break;
        }
        return couleurN;
    }

    public static boolean déplacementBlanc(int ligneD, int colonneD, int ligneF, int colonneF, String[][] piece){
        Scanner sc = new Scanner(System.in);
        boolean Possible=false;
        switch (piece[ligneD][colonneD].charAt(1)) {
            case '♙':
                if(colonneD!=colonneF){
                    Possible=Deplacement.prisePionBlanc(ligneD,colonneD,ligneF,colonneF,piece);
                }
                else {
                    Possible=Interactionpiece.Mouvementpiece.PionBlanc(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♖':
                if (Interactionpiece.Mouvementpiece.Tour(ligneD,colonneD,ligneF,colonneF)){
                    Possible=Interactionpiece.Mouvementpiece.VerifTour(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♘':
                Possible=Interactionpiece.Mouvementpiece.Cavalier(ligneD,colonneD,ligneF,colonneF);
                break;
            case '♗':
                if (Interactionpiece.Mouvementpiece.Fou(ligneD,colonneD,ligneF,colonneF)){
                    Possible=Interactionpiece.Mouvementpiece.VerifFou(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♕':
                if (Interactionpiece.Mouvementpiece.Reine(ligneD,colonneD,ligneF,colonneF)){
                    Possible=Interactionpiece.Mouvementpiece.VerifReine(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♔':
                /*
                int roque;
                int choix;
                if ( ( (ligneF == 7 && colonneF == 2 ) || (ligneF == 7 && colonneF == 6 ) ) && piece[7][4].charAt(1)=='♔' && (piece[7][0].charAt(1)=='♖' || piece[7][7].charAt(1)=='♖') ){
                    System.out.println("Voulez vous faire le Roque ? (1- Oui / 2- Non)");
                    roque = sc.nextInt();
                    if (roque==1) {
                        do{
                            System.out.println("Voulez vous faire un Grand Roque (1) ou Petit Roque (2) ?");
                            choix = sc.nextInt();
                        }while(choix!=1 && choix!=2);
                        if (choix==1) {
                            Possible = Deplacement.GrandRoque();
                        }
                        else {
                            Possible = Deplacement.PetitRoque();
                        }
                    }
                }
                else {
                 */
                    Possible = Interactionpiece.Mouvementpiece.Roi(ligneD, colonneD, ligneF, colonneF);
                //}
                break;
        }
        return Possible;
    }
    public static boolean déplacementNoir(int ligneD, int colonneD, int ligneF, int colonneF,String[][] piece){
        Scanner sc = new Scanner(System.in);
        boolean Possible=false;
        switch (piece[ligneD][colonneD].charAt(1)) {
            case '♟':
                if(colonneF!=colonneD){
                    Possible=Interactionpiece.Deplacement.prisePionNoir(ligneD,colonneD,ligneF,colonneF,piece);
                }
                else {
                    Possible=Interactionpiece.Mouvementpiece.PionNoir(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♜':
                if (Interactionpiece.Mouvementpiece.Tour(ligneD,colonneD,ligneF,colonneF)){
                    Possible=Interactionpiece.Mouvementpiece.VerifTour(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♞':
                Possible=Interactionpiece.Mouvementpiece.Cavalier(ligneD,colonneD,ligneF,colonneF);
                break;
            case '♝':
                if (Interactionpiece.Mouvementpiece.Fou(ligneD,colonneD,ligneF,colonneF)){
                    Possible=Interactionpiece.Mouvementpiece.VerifFou(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♛':
                if (Interactionpiece.Mouvementpiece.Reine(ligneD,colonneD,ligneF,colonneF)){
                    Possible=Interactionpiece.Mouvementpiece.VerifReine(ligneD,colonneD,ligneF,colonneF, piece);
                }
                break;
            case '♚':
                /*
                int roque;
                int choix;
                if ( ( (ligneF==0 && colonneF==2 )|| (ligneF==0 && colonneF==6 ) ) && piece[0][4].charAt(1)=='♚' && (piece[0][0].charAt(1)=='♜' || piece[0][7].charAt(1)=='♜') ){
                    System.out.println("Voulez vous faire le Roque ? (1- Oui / 2- Non)");
                    roque = sc.nextInt();
                    if (roque==1) {
                        do {
                            System.out.println("Voulez vous faire un Grand Roque (1) ou Petit Roque (2) ?");
                            choix = sc.nextInt();
                        } while (choix!=1 && choix!=2);
                        if (choix==1) {
                            Possible = Deplacement.GrandRoque();
                        }
                        else {
                            Possible = Deplacement.PetitRoque();
                        }
                    }
                }
                else {

                 */
                    Possible = Interactionpiece.Mouvementpiece.Roi(ligneD, colonneD, ligneF, colonneF);
                //}
                break;
        }
        return Possible;
    }

    public static String pseudo() {
        Scanner scanner = new Scanner(System.in);
        String PseudoJoueur;
        int ConfirmationPseudo;
        do {
            System.out.println(ANSI_BLUE + "Entrer votre pseudo : " + ANSI_RESET);
            PseudoJoueur = scanner.nextLine();
            System.out.println(ANSI_YELLOW + "Votre pseudo est bien : " + PseudoJoueur + " ?  ( 1 = Oui      2 = Non )" + ANSI_RESET);
            ConfirmationPseudo = scanner.nextInt();
            scanner.nextLine(); // Consomme la ligne restante pour éviter les sauts
        } while (ConfirmationPseudo != 1);
        return PseudoJoueur;
    }

    public static int chrono () {
        Timer chrono = new Timer();
        chrono.schedule(new TimerTask() {
            int time = 1000;

            @Override
            public void run() {
                int minutes = time / 60;
                int seconds = time % 60;
                String timeFormatted = String.format("%02d:%02d", minutes, seconds);
                //System.out.println("\033[5;1H temps : " + timeFormatted + "          ");

                if(time == 0){
                    System.out.println(ANSI_RED + "Temps écoulé !" + ANSI_RESET);
                    cancel();
                }
                time--;
            }
        }, 0, 1000);
        return chrono.purge();
    }



}
