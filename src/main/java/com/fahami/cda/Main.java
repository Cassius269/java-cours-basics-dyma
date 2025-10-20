package com.fahami.cda;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // // Les variables
        // byte reference = 127; // valeurs numériques compris entre -128 et +127
        // int result = 1000000000;
        // var result2 = 128;
        // String contentArticle = "Le contenu de mes variables : %s, %s et %s";

        // System.out.printf(contentArticle, reference, result, result2); 

        // // Les types
        // boolean isArrived = true;
        // System.out.println(isArrived); 
        // IO.println("Booléen : " + isArrived);

        // long entierLong = 9851351231231l;
        // IO.println("Entier long : " + entierLong);

        // float coordonnateX = 123.4544564564654f;
        // float coordonnateY = 186.15646546f;

        // IO.println(coordonnateX + "<>" + coordonnateY);

        // // Inférence : capacité du compilateur à deviner le type d'une variable tout au long du programme sans qu'il soit précisé par le programmeur
        // var isReady = true;
        // var state = isReady ? "oui" : "non";
        // IO.println("Prêt à jouer au foot ? " + state);


        // // Conversion de type 
        // byte fromByte = 127;
        // int toInt = fromByte;

        // IO.println(fromByte);

        // // Le cast
        // // Caster une valeur numérique en chaîne de caractères
        // int valeurLettreD = 100;
        // char d = (char) valeurLettreD;
        // System.out.printf("La lettre %s a pour valeur numérique %s \n", d, valeurLettreD);

        // // Le cast peut génèrer de la perte d'informations
        // float fromFloat = 12.5f;
        // toInt = (int) fromFloat;
        // IO.println(toInt);

        // int fromInt = 123419280;
        // byte toByte = (byte) fromInt; // si plage de valeur
        // IO.println(toByte);

        // // Caster le type int en type float
        // fromInt = 10; // assigner une nouvelle valeur à la variable fromInt
        // float toFloat = fromInt; // il s'agit d'une conversion implicite car int et float ont une taille équivalent d'occupation mémoire (32 bits)

        // System.out.printf("La valeur de toFloat avec après conversion de type d'un int: %s",toFloat);

        // // Caster le type float vers le type int
        // float numberFloat = 10.5f;
        // toInt = (int) numberFloat; // Le casting est explicite car il y a perte d'information de la partie décimale
        // IO.println(numberFloat);

        // Les opérateurs
        float division = 5.0f/2;
        int modulo = 5%2;
        char letter = 'b';
        int addition = 8;
        // addition%=2;
        // --addition;
        IO.println(--addition);
        IO.println(addition);

        // Immuabilité et mutabilité
        final int nombre = 6;
        IO.println(nombre);

        String s = "a";
        s= s.concat("b"); // similaire à s+="a";
        IO.println(s);

        double result = 10.0/Float.POSITIVE_INFINITY;
        IO.println(result);

        // Exo 1.Manipulation et conversion des types
        int age = 25;
        int year = 3;
        int futurAge = age+year;
        IO.println(futurAge);

        double price = 19.99;
        int intPrice = (int) price;
        IO.println(intPrice);

        int a = 7;
        int b = 3;
        IO.println(a/b);
        IO.println(a%b);
        IO.println((double) a / b); //le caste permet de récuperer la précision du calcul avec des décimaux

        // Exo2. calcul de moyenne et gestion de précision
        int note1 = 15;
        int note2 = 12;
        int note3 = 17;

        double moyenne =  (double) (note1+note2+note3)/3; // conversion implicite int est plus petit en taille que double
        IO.println(moyenne);

        int intMoyenne = (int) moyenne;
        IO.println(intMoyenne);

        char codeASCII = 'a';
        IO.println((int) codeASCII);
        IO.println((char) (codeASCII+5));

        // Exo3. Mutabilité et manipulation de chaîne de caractères
        String message = "Java est immuable";
        String newMessage = message.replace("immuable", "puissant");
        IO.println(message);
        IO.println(newMessage);
        // Les deux messages ont des valeurs differentes

        StringBuilder info = new StringBuilder("Développement");
        info.append(" en Java");
        IO.println("StringBuilder inversé : " + info.reverse());
        info.delete(info.length()-5, info.length());
        IO.println("StringBuilder tronqué : " + info);

        String newInfo = info.toString();
        IO.println("String : " + newInfo);

        String s1 = "100";
        String s2 = "200";
        int resultat = Integer.parseInt(s1)+Integer.parseInt(s2);
        IO.println(resultat);

    }
}