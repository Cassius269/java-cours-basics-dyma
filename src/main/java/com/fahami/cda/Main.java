package com.fahami.cda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

    //    boolean isAdult = true;
    //    if(isAdult) IO.println("Le joueur est majeur");
    //     System.out.println(isAdult);
        
    //     int age = 45;

    //     if(age >= 45) IO.println("Le joueur a 45 ans ou plus");

    //     // La saisie utiliasteur 
    //     // Scanner saisieUtilisateur = new Scanner(System.in);
    //     // IO.println("se présenter :");
    //     // String present = saisieUtilisateur.nextLine();

    //     // IO.println(present);
    //     String saisieUtiilisateur = IO.readln("Votre âge :");
    //     age = Integer.parseInt(saisieUtiilisateur);

    //     if(age >= 18){
    //         IO.println("Vous êtes majeur(e)");
    //     }else if(age > 0 && age < 18){
    //         IO.println("Vous êtes mineur(e)");
    //     }else if(age <= 0) {
    //         IO.println("L'âge n'est pas valide");
    //     }else {
    //         IO.println("Veuillez contacter le service client");
    //     }

    //     // Le switch
    //     switch (age) {
    //         case  10:
    //             IO.println("Vous avez 10 ans");
    //             break;
    //         case 18 :
    //             IO.println("Vous avez 18 ans");
    //             break;
    //         case 50 :
    //             IO.println("Vous avez 50 ans");
    //         default:
    //             break;
    //     }

    //     // Le ternaire 
    //     String message;

    //     boolean isSunset = false;

    //     do {
    //         message = IO.readln("Est-ce que le soleil est couché ?");
    //         if(message.equals("oui") || message.equals("non")) {
    //             isSunset = message.equals("oui") ? true : false;
    //         }
         
    //     } while (message.equals("non") || message.equals("oui")); // retravailler la condition

    //     IO.println(isSunset ? "Le soleil est couché" : "Le soeil est levé");
    

    // LES ITERABLES
    // Les tableaux
    int[] tab = {1,2,3};// un tableau initialisé de 3 élements
    IO.println(Arrays.toString(tab));

    int[] tab2 = new int[10]; // un tableau de 10 élements max
    tab2[0] = 2;
    IO.println(Arrays.toString(tab2));
    IO.println(tab2[0]);
    
    // IO.println(tab[3]); // erreur de compilation: index dépassé
    
    // Les listes
    List<Integer> listNumbers = new ArrayList<>();
    listNumbers.add(2);
    listNumbers.add(7);
    listNumbers.add(10);

    IO.println(listNumbers.get(1));
    }
}