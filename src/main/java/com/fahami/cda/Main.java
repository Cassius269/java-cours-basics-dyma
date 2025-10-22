package com.fahami.cda;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        String result = "resultat : " + add(1,3);
        IO.println(result);

        String fullName = display("Jean", "DUPONT");
        IO.println(fullName);
    }

    /**
     * Méthode pour additionner deux nombres
     * @param a Le premier nombre
     * @param b Le deuxième nombre
     * @return la somme des deux nombres en entrée
     */
    private static int add(int a, int b){
        return a+b;
    }

    /**
     * Méthode pour retourner le nom complet d'une personne
     * @param firstname Le prénom
     * @param lastname Le nom de famille
     * @return  le nom complet d'une personne
     */
    public static String display(String firstname, String lastname){
        return firstname + " " + lastname;
    }
}
