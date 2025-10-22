package com.fahami.cda;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
       
        run(100); // appel de la fonction statique run()
        String eatenFood = eat(new String[] {"salade", "coca"});
        IO.println(eatenFood);
    }

    /**
     * Méthode pour courrir
     * @param speed la vitesse pendant la course
     */
    public static void run(int speed){
        IO.println("Courrir à une vitesse de " + speed + "km/h.");
    }

    public static String eat(String[] foods){
        String collectionFoods = "";

        for (String food : foods) {
                    // IO.println(food);
                    collectionFoods = String.join(",",foods); // faire une phrase des repas mangés
        }

        return "L'utilisateur a mangé de " + collectionFoods;
    }
    }
