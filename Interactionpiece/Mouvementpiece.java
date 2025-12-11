package Interactionpiece;

import Echec.Plateau;

import static Echec.Plateau.piece;

public class Mouvementpiece {

    public static boolean Cavalier(int ligneD, int colonneD,int ligneF, int colonneF){
        if (ligneF==ligneD+2 && colonneF==colonneD+1){
            return true;
        }
        else if(ligneF==ligneD+2 && colonneF==colonneD-1){
            return true;
        }
        else if(ligneF==ligneD-2 && colonneF==colonneD+1){
            return true;
        }
        else if(ligneF==ligneD-2 && colonneF==colonneD-1){
            return true;
        }
        else if(ligneF==ligneD+1 && colonneF==colonneD+2){
            return true;
        }
        else if(ligneF==ligneD-1 && colonneF==colonneD+2){
            return true;
        }
        else if(ligneF==ligneD+1 && colonneF==colonneD-2){
            return true;
        }
        else if(ligneF==ligneD-1 && colonneF==colonneD-2){
            return true;
        }
        else {
            return false;
        }
    }

    public static boolean PionBlanc(int ligneD, int colonneD, int ligneF, int colonneF, String[][] piece) {
        // Vérifie si le déplacement est vertical (colonne identique)
        if (colonneF == colonneD) {
            // Déplacement de 1 case en avant
            if (ligneF == ligneD - 1 && (piece[ligneF][colonneF].charAt(1)==' ')) {
                return true;
            }
            // Déplacement de 2 cases en avant depuis la position initiale
            if (ligneD == 6 && ligneF == ligneD - 2 && piece[ligneD - 1][colonneF].charAt(1)== ' ' && piece[ligneF][colonneF].charAt(1)==' ') {
                return true;
            }
        }
        return false;
    }

    public static boolean PionNoir(int ligneD, int colonneD, int ligneF, int colonneF, String[][] piece) {
        // Vérifie si le déplacement est vertical (colonne identique)
        if (colonneF == colonneD) {
            // Déplacement de 1 case en avant
            if (ligneF == ligneD + 1 && (piece[ligneF][colonneF].charAt(1)==' ')) {
                return true;
            }
            // Déplacement de 2 cases en avant depuis la position initiale
            if (ligneD == 1 && ligneF == ligneD + 2 && piece[ligneD + 1][colonneF].charAt(1)== ' ' && piece[ligneF][colonneF].charAt(1)==' ') {
                return true;
            }
        }
        return false;
    }

    public static boolean Fou(int ligneD, int colonneD,int ligneF, int colonneF) {

        for (int i = -7; i < 8; i++) {
            if (ligneF == ligneD + i && colonneF == colonneD + i) {
                return true;
            }
        }
        for (int i = -7; i < 8; i++) {
            if (ligneF == ligneD + i && colonneF == colonneD - i) {
                return true;
            }
        }
        for (int i = 0; i < 8; i++) {
            if (ligneF == ligneD - i && colonneF == colonneD - i) {
                return true;
            }
        }
        for (int i = 0; i < 8; i++) {
            if (ligneF == ligneD - i && colonneF == colonneD + i) {
                return true;
            }
        }

        return false;
    }
    public static boolean VerifFou(int ligneD, int colonneD, int ligneF, int colonneF, String[][] piece) {

        boolean Libre = true;
        // Déplacement en haut à gauche
        if (ligneF < ligneD && colonneF < colonneD) {
            for (int i = 1; i < (ligneD - ligneF); i++) {
                if (piece[ligneD - i][colonneD - i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }
        // Déplacement en haut à droite
        else if (ligneF < ligneD && colonneF > colonneD) {
            for (int i = 1; i < (ligneD - ligneF) ; i++) {
                if (piece[ligneD - i][colonneD + i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }
        // Déplacement en bas à gauche
        else if (ligneF > ligneD && colonneF < colonneD) {
            for (int i = 1; i < ligneF - ligneD; i++) {
                if (piece[ligneD + i][colonneD - i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }
        // Déplacement en bas à droite
        else if (ligneF > ligneD && colonneF > colonneD) {
            for (int i = 1; i < ligneF - ligneD; i++) {
                if (piece[ligneD + i][colonneD + i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }
        return Libre;
    }

    public static boolean Reine(int ligneD, int colonneD,int ligneF, int colonneF){

        for (int i = -7; i < 8; i++) {
            if (ligneF == ligneD + i && colonneF == colonneD) {
                return true;
            }
        }
        for (int i = -7; i < 8; i++) {
            if (ligneF == ligneD && colonneF == colonneD + i) {
                return true;
            }
        }
        for (int i = -7; i < 8; i++) {
            if (ligneF == ligneD + i && colonneF == colonneD + i) {
                return true;
            }
        }
        for (int i = -7; i < 8; i++) {
            if (ligneF == ligneD + i && colonneF == colonneD - i) {
                return true;
            }
        }
        for (int i = 0; i < 8; i++) {
            if (ligneF == ligneD - i && colonneF == colonneD - i) {
                return true;
            }
        }
        for (int i = 0; i < 8; i++) {
            if (ligneF == ligneD - i && colonneF == colonneD + i) {
                return true;
            }
        }
        return false;
    }
    public static boolean VerifReine(int ligneD, int colonneD,int ligneF, int colonneF, String[][] piece){
        boolean Libre=true;
        if (ligneF==ligneD){
            if (colonneF<colonneD){ //la reine se déplace vers la gauche
                for (int i = colonneD-1; i > colonneF+1; i--) {
                    if ( (piece[ligneD][i].charAt(1))!= ' '){
                        Libre=false;
                    }
                }
            }
            else {// la reine se déplace vers la droite
                for (int i = colonneD+1; i < colonneF-1; i++) {
                    if ((piece[ligneD][i].charAt(1))!= ' '){
                        Libre=false;
                    }
                }
            }
        }
        else if (colonneF==colonneD){
            if (ligneF<ligneD){ //la reine se déplace vers le haut
                for (int i = ligneD-1; i > ligneF+1; i--) {
                    if ((piece[i][colonneD].charAt(1))!=' '){
                        Libre=false;
                    }
                }
            }
            else{
                for (int i = ligneD+1; i < ligneF-1; i++) {//la reine se déplace vers le bas
                    if (piece[i][colonneD].charAt(1)!=' '){
                        Libre=false;
                    }
                }
            }
        }
        // Déplacement en haut à gauche
        else if (ligneF < ligneD && colonneF < colonneD) {
            for (int i = 1; i < Math.abs(ligneF - ligneD)-1; i++) {
                if (piece[ligneD - i][colonneD - i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }
        // Déplacement en haut à droite
        else if (ligneF < ligneD && colonneF > colonneD) {
            for (int i = 1; i < Math.abs(ligneF - ligneD)-1; i++) {
                if (piece[ligneD - i][colonneD + i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }
        // Déplacement en bas à gauche
        else if (ligneF > ligneD && colonneF < colonneD) {
            for (int i = 1; i < Math.abs(ligneF - ligneD)-1; i++) {
                if (piece[ligneD + i][colonneD - i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }
        // Déplacement en bas à droite
        else if (ligneF > ligneD && colonneF > colonneD) {
            for (int i = 1; i < Math.abs(ligneF - ligneD)-1; i++) {
                if (piece[ligneD + i][colonneD + i].charAt(1)!=' ') {
                    Libre = false;
                    break;
                }
            }
        }

        return Libre;
    }

    public static boolean Tour(int ligneD, int colonneD,int ligneF, int colonneF){
        if (ligneD!=ligneF && colonneD!=colonneF){
            return false;
        }
        else {
            return true;
        }
    }
    public static boolean VerifTour(int ligneD, int colonneD,int ligneF, int colonneF, String[][] piece){
        boolean Libre=true;
        if (ligneF==ligneD){
            if (colonneF<colonneD){ //la tour se déplace vers la gauche
                for (int i = colonneD-1; i > colonneF; i--) {
                    if ( (piece[ligneD][i].charAt(1))!= ' '){
                        Libre=false;
                    }
                }
            }
            else {// la tour se déplace vers la droite
                for (int i = colonneD+1; i < colonneF; i++) {
                    if ((piece[ligneD][i].charAt(1))!= ' '){
                        Libre=false;
                    }
                }
            }
        }
        else {
            if (ligneF<ligneD){ //la tour se déplace vers le haut
                for (int i = ligneD-1; i > ligneF; i--) {
                    if ((piece[i][colonneD].charAt(1))!=' '){
                        Libre=false;
                    }
                }
            }
            else{
                for (int i = ligneD+1; i < ligneF; i++) {//la tour se déplace vers le bas
                    if (piece[i][colonneD].charAt(1)!=' '){
                        Libre=false;
                    }
                }
            }
        }
        return Libre;
     }

    public static boolean Roi(int ligneD, int colonneD,int ligneF, int colonneF){
        if (ligneF==ligneD+1 && colonneF==colonneD+1){
            return true;
        }
        else if (ligneF==ligneD && colonneF==colonneD+1) {
            return true;
        }
        else if (ligneF==ligneD-1 && colonneF==colonneD+1) {
            return true;
        }
        else if (ligneF==ligneD+1 && colonneF==colonneD) {
            return true;
        }
        else if (ligneF==ligneD-1 && colonneF==colonneD) {
            return true;
        }
        else if (ligneF==ligneD+1 && colonneF==colonneD-1) {
            return true;
        }
        else if (ligneF==ligneD && colonneF==colonneD-1) {
            return true;
        }
        else if (ligneF==ligneD-1 && colonneF==colonneD-1) {
            return true;
        }
        else {
            return false;
        }
    }

}
