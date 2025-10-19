package com.fahami.cda;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // Les variables
        byte reference = 127; // valeurs numériques compris entre -128 et +127
        int result = 1000000000;
        var result2 = 128;
        String contentArticle = "Le contenu de mes variables : %s, %s et %s";

        System.out.printf(contentArticle, reference, result, result2); 

        // Les types
        boolean isArrived = true;
        System.out.println(isArrived); 
        IO.println("Booléen : " + isArrived);

        long entierLong = 9851351231231l;
        IO.println("Entier long : " + entierLong);

        float coordonnateX = 123.4544564564654f;
        float coordonnateY = 186.15646546f;

        IO.println(coordonnateX + "<>" + coordonnateY);

        // Inférence : capacité du compilateur à deviner le type d'une variable tout au long du programme sans qu'il soit précisé par le programmeur
        var isReady = true;
        var state = isReady ? "oui" : "non";
        IO.println("Prêt à jouer au foot ? " + state);


        // Conversion de type 
        byte fromByte = 127;
        int toInt = fromByte;

        IO.println(fromByte);

        // Le cast
        // Caster une valeur numérique en chaîne de caractères
        int valeurLettreD = 100;
        char d = (char) valeurLettreD;
        System.out.printf("La lettre %s a pour valeur numérique %s \n", d, valeurLettreD);

        // Le cast peut génèrer de la perte d'informations
        float fromFloat = 12.5f;
        toInt = (int) fromFloat;
        IO.println(toInt);

        int fromInt = 123419280;
        byte toByte = (byte) fromInt; // si plage de valeur
        IO.println(toByte);

        // Caster le type int en type float
        fromInt = 10; // assigner une nouvelle valeur à la variable fromInt
        float toFloat = fromInt; // il s'agit d'une conversion implicite car int et float ont une taille équivalent d'occupation mémoire (32 bits)

        System.out.printf("La valeur de toFloat avec après conversion de type d'un int: %s",toFloat);

        // Caster le type float vers le type int
        float numberFloat = 10.5f;
        toInt = (int) numberFloat; // Le casting est explicite car il y a perte d'information de la partie décimale
        IO.println(numberFloat);

        

    }
}