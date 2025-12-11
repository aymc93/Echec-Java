package Echec;
import Interactionpiece.ConditiondeFin;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JeuTest {

    @Test
    void déplacementBlanc() {
        String[][] Plateau=
                {
                        {" ♜"," ♞"," ♝"," ♛"," ♚"," ♝"," ♞"," ♜",},
                        {" ♟"," ♟"," ♟"," ♟","  "," ♟"," ♟"," ♟",},
                        {"   ","  ","   ","   ","   ","  ","   ","   ",},
                        {" ♙"," ♟","   ","   ","   ","  ","   ","   ",},
                        {"   "," ♕","   ","   ","   ","  ","   ","   ",},
                        {"   ","  ","   "," ♙"," ♟"," ♖","   ","  ",},
                        {" ♙","  "," ♙"," ♙"," ♙"," ♙","  "," ♙",},
                        {" ♖"," ♘"," ♗","   "," ♔"," ♗"," ♘","   ",},
                };
        assertTrue(Jeu.déplacementBlanc(5,5, 5,7,Plateau));//Tour blanche droite
        assertFalse(Jeu.déplacementBlanc(7,0, 5,0,Plateau));//Tour blanche haut bloqué
        assertFalse(Jeu.déplacementBlanc(7,0, 5,2,Plateau));//Tour blanche diago
        assertFalse(Jeu.déplacementBlanc(7,0, 6,1,Plateau));//Tour blanche diago libre
        assertTrue(Jeu.déplacementBlanc(7,1,6,3,Plateau));//Cheval (La case d'arrivé est déjà exclu dans les saisies)
        assertTrue(Jeu.déplacementBlanc(7,2,5,0,Plateau));//Fou chemin gauche vide
        assertTrue(Jeu.déplacementBlanc(7,5,5,7,Plateau));//Fou chemin droit vide
        assertFalse(Jeu.déplacementBlanc(7,2,5,4,Plateau));//Fou chemin droit bloqué
        assertFalse(Jeu.déplacementBlanc(7,5,5,3,Plateau));//Fou chemin gauche bloqué
        assertTrue(Jeu.déplacementBlanc(4,1,4,4,Plateau));//Reine ligne
        assertTrue(Jeu.déplacementBlanc(4,1,2,3,Plateau));//Reine diago


        String[][] Plateau2=
        {
            {" ♜"," ♞"," ♝"," ♛"," ♚"," ♝"," ♞"," ♜",},
            {" ♟","  "," ♟"," ♟"," ♟"," ♟"," ♟"," ♟",},
            {"   ","  ","   ","   ","  ","  ","   ","   ",},
            {" ♙"," ♟","   ","   ","  "," ♟"," ♙","   ",},
            {"   ","  ","   ","   ","  ","  ","   ","   ",},
            {"   ","  ","  "," ♙"," ♟"," ♙","   ","   ",},
            {"  "," ♙"," ♙"," ♙"," ♙"," ♙"," ♙"," ♙",},
            {" ♖"," ♘"," ♗"," ♕"," ♔"," ♗"," ♘"," ♖",},
        };

        assertTrue(Jeu.déplacementBlanc(6,2,4,2, Plateau2));//Pion initiale
        assertFalse(Jeu.déplacementBlanc(5,3,3,3, Plateau2));//Pion non initiale 2 case
        assertTrue(Jeu.déplacementBlanc(5,3,4,3, Plateau2));//Pion non initiale 1 case
        assertTrue(Jeu.déplacementBlanc(6,3,5,4, Plateau2));//PrisePionBlanc normal
        assertTrue(Jeu.déplacementBlanc(3,0,2,1, Plateau2));//PriseEnPassantPionBlanc
        assertFalse(Jeu.déplacementBlanc(6,5,4,5, Plateau2));//Pion chemin bloqué initiale
        assertTrue(Jeu.déplacementBlanc(3,6,2,5, Plateau2));//PriseEnPassantPionBlanc
    }

    @Test
    void déplacementNoir() {

        String[][] Plateau=
                {
                        {" ♜"," ♞"," ♝"," ♛"," ♚"," ♝"," ♞"," ♜",},
                        {" ♟","  "," ♟"," ♟","   "," ♟"," ♟","  ",},
                        {"   ","  ","   ","   "," ♟","  ","   ","   ",},
                        {"   ","  ","   ","   ","   ","  ","   ","   ",},
                        {"   "," ♟"," ♙","   ","   ","  ","   ","   ",},
                        {" ♙","  ","   ","   ","   ","  ","   ","   ",},
                        {"   "," ♙","   "," ♙"," ♙"," ♙"," ♙"," ♙",},
                        {" ♖"," ♘"," ♗"," ♕"," ♔"," ♗"," ♘"," ♖",},
                };
        assertFalse(Jeu.déplacementNoir(0,0,7,0,Plateau));//Tour noir bloqué en bas
        assertTrue(Jeu.déplacementNoir(0,7,4,7,Plateau));//Tour noir libre en bas
        assertFalse(Jeu.déplacementNoir(0,7,7,7,Plateau));//Tour noir libre en bas
        assertFalse(Jeu.déplacementNoir(0,3,7,3,Plateau));//Reine bloqué par pion en bas
        assertFalse(Jeu.déplacementNoir(0,3,5,1,Plateau));//Reine bloqué par pion en bas à gauhe
        assertTrue(Jeu.déplacementNoir(0,4,1,4,Plateau));//Roi libre en bas
        assertTrue(Jeu.déplacementNoir(0,5,2,3,Plateau));//Fou noir libre bas gauche
        assertTrue(Jeu.déplacementNoir(0,6,2,7,Plateau));//Cheval noir
        assertTrue(Jeu.déplacementNoir(4,1,5,0,Plateau));//PriseNoir normal
        assertTrue(Jeu.déplacementNoir(4,1,5,2,Plateau));//PriseEnPassantNoir

    }

    @Test
    void Fin(){
        String[][] Plateau=
                {
                        {" ♜"," ♞"," ♝"," ♛"," ♚"," ♝"," ♞"," ♜",},
                        {" ♟","  "," ♟"," ♟","   "," ♟"," ♟","  ",},
                        {"   ","  ","   ","   "," ♟","  ","   ","   ",},
                        {"   ","  ","   ","   ","   ","  ","   ","   ",},
                        {"   "," ♟"," ♙","   ","   ","  ","   ","   ",},
                        {" ♙","  ","   ","   ","   ","  ","   ","   ",},
                        {"   "," ♙","   "," ♙"," ♙"," ♙"," ♙"," ♙",},
                        {" ♖"," ♘"," ♗"," ♕"," ♔"," ♗"," ♘"," ♖",},
                };

        assertFalse(ConditiondeFin.Fin(Plateau));
        String[][] Plateau2=
                {
                        {" ♜"," ♞"," ♝","  ","  "," ♝"," ♞"," ♜",},
                        {" ♟","  "," ♟"," ♟","   "," ♟"," ♟","  ",},
                        {"   ","  ","   ","   "," ♟","  ","   ","   ",},
                        {"   ","  ","   ","   ","   ","  ","   ","   ",},
                        {"   "," ♟"," ♙","   ","   ","  ","   ","   ",},
                        {" ♙","  ","   ","   ","   ","  ","   ","   ",},
                        {"   "," ♙","   "," ♙"," ♙"," ♙"," ♙"," ♙",},
                        {" ♖"," ♘"," ♗"," ♕"," ♔"," ♗"," ♘"," ♖",},
                };
        assertTrue(ConditiondeFin.Fin(Plateau2));
    }
}