package com.fahami.cda;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        /*
         * 🔹 Exercice 1 – Validateur de nombre et multiplication
Objectif : Manipuler les conditions simples (if-else) et une boucle for de base.

Énoncé :
    Déclare une variable int nommée nombre avec une valeur de ton choix.

    Utilise une structure if-else pour vérifier si le nombre est positif, négatif ou égal à zéro. Affiche un message approprié pour chaque cas.

    Si le nombre est positif, utilise une boucle for pour afficher la table de multiplication de ce nombre de 1 à 10 (par exemple : "5 x 1 = 5", "5 x 2 = 10", etc.).

    Si le nombre est négatif, affiche "Nombre négatif : pas de table de multiplication".

    Si le nombre est zéro, affiche "Le nombre est zéro".

        //  */

        // String  prompt = IO.readln("Saisir un nombre : ");
        // int number = Integer.parseInt(prompt);

        //  if(number > 0) {
        //     IO.println("Nombre positif");
        //     for(int i =0 ; i <= 10; i++){
        //         System.out.printf("%s * %s = %s \n", number, i, number*i);
        //     }
        //  }else if (number < 0) {
        //     IO.println("Nombre négatif : pas de table de multiplication");
        //  }else if (number == 0) {
        //     IO.println("Le nombre est zéro");
        //  }else {
        //     IO.println("Cas non prévu");
        //  }

         /*
          * 🔹 Exercice 2 – Calculateur de somme et nombres pairs
    Objectif : Combiner while, conditions imbriquées et utiliser continue.
    Énoncé :
    Déclare une variable int nommée limite avec la valeur 20.

    Utilise une boucle while pour parcourir tous les nombres de 1 à limite.
    Pour chaque nombre :
    Si le nombre est divisible par 3 ET par 5, affiche "FizzBuzz" et passe à l'itération suivante (utilise continue).
    Si le nombre est divisible uniquement par 3, affiche "Fizz".
    Si le nombre est divisible uniquement par 5, affiche "Buzz".
    Sinon, affiche simplement le nombre.
    Après la boucle, calcule et affiche la somme de tous les nombres pairs entre 1 et limite.
    */
        
        //  int limit = 20;
        //  int i = 1;
        //  int sum = 0;

        //  while (i <= limit) {
        //     if(i%3 == 0 && i%5 == 0){
        //         IO.println("FizzBuzz" );
        //         i++;
        //         continue; // sauter à l'itération suivante
        //     }else if (i%3 == 0) {
        //         IO.println("Fizz");

        //     }else if (i%5 == 0) {
        //         IO.println("Buzz");
        //     }else {
        //         IO.println(i);
        //     }

        //     if(i%2 == 0){
        //         sum+= i;
        //     }

        //     i++;
        //  }
         
        //  IO.println(sum);

             /*
     * 🔹 Exercice 3 – Jeu du nombre mystère avec validations
Objectif : Créer une logique complexe avec boucles imbriquées, conditions multiples et break.

Énoncé :
    Déclare une variable int nommée nombreMystere avec une valeur secrète entre 1 et 100.
    Déclare une variable int nommée tentative pour simuler les essais de l'utilisateur (tu peux tester avec différentes valeurs).
    Utilise une boucle for limitée à 7 essais maximum.
    Pour chaque essai :
        Compare tentative avec nombreMystere.
        Si tentative est égal à nombreMystere, affiche "Bravo ! Trouvé en X essais !" et arrête la boucle avec break.
    Si tentative est trop petit, affiche "Trop petit ! Essai X/7".
    Si tentative est trop grand, affiche "Trop grand ! Essai X/7".
    Si les 7 essais sont épuisés sans trouver le nombre, affiche "Perdu ! Le nombre était : [nombreMystere]".
   Bonus : Ajoute une validation pour rejeter les tentatives hors de la plage 1-100 avec un message d'erreur (utilise continue pour ne pas compter cet essai).
     */
    SecureRandom random = new SecureRandom();
     int mysteryNumber = random.nextInt(100 ) + 1;
     IO.println(mysteryNumber);
     int attempt = 0;
     
     // Demander à l'utilisateur de saisir un nombre aléatoire
     // verifier s'il a trouvé le bon numéro
     // Il a droit à 7 tentatives
     do {
        String saisieUtilisateur = IO.readln("Saisir un nombre : ");
        int number = Integer.parseInt(saisieUtilisateur); 

        if(number < 1 || number > 100) {
            IO.println("Le nombre doit être compris en 1 et 100");
            continue; // Sauter à la boucle suivante
        }

        if( number == mysteryNumber){
            IO.println("Bravo ! Trouvé en " + ++attempt + " essais !");
            break;
        }

        if(number < mysteryNumber) {
            IO.println("Trop petit ! Essai " + (attempt+1) + "/7");
        }

        if(number > mysteryNumber) {
            IO.println("Trop grand ! Essai " + (attempt+1) + "/7");
        }
        
        attempt++;
        if(attempt == 7) {
            IO.println("Perdu ! Le nombre était : " + mysteryNumber);
        }
     } while (attempt < 7);
    }
    }
