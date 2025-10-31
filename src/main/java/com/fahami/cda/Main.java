package com.fahami.cda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // Les tableaux 
        System.out.println("Hello world!");
        
        int[] notes = {3,5,6,5,6};

        IO.println(notes);
        for(int note: notes){
            IO.println(note);
        }

        String[] students = new String[10];
        students[0] = "Jean";
        students[1] = "Pierre";

        // Les tableaux à deux dimensions
        int[][] coordonates= {
            {1,3}, 
            {5,6}
        };

       IO.println(coordonates[1][1]);
       IO.println(Arrays.toString(coordonates[0]));

       // Les listes
       List<Integer> numbers = new ArrayList<>();
       numbers.add(2);
       numbers.add(8);
       numbers.add(11);
    
       numbers.set(1,5); // ajouter une valeur à l'index 1
       numbers.add(0,6);

       numbers.remove(1); // supprimer une valeur de la liste
       numbers.remove(0);
       
       IO.println(numbers.contains(5)); // vérifier la présence d'une valeur
       if(numbers.contains(5)){
        IO.println("La liste des nombres contient 5");
       };

       for (Integer number : numbers) {
            IO.println(number);
       }

       // Les sets
       Set<String> players = new HashSet<>();
       players.add("Jean");
       players.add("Kamel");
       players.add(null); // accepte les nuls
       players.add("Jean");// n'accepte pas les doublons
       players.add("Nadia");
       players.add(null); // n'accepte pas les doublons

       IO.println(players);

       if(players.contains("Jean")){
        IO.println("Jean est présent dans le hashSet");
       }

       // Pas de méthode get ni set, mais on peut itérer sur les valeurs de l'ensemble
       for (String player : players) {
            IO.println(player);
       }

       // Les ensemble triés
        Set<Integer> sortedNumbers = new TreeSet<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                // Exemple tri décroissant
                return o2.compareTo(o1);
            }
        });

       sortedNumbers.add(10);
       sortedNumbers.add(50);
       sortedNumbers.add(2);
       sortedNumbers.add(10);// n'accepte pas les doublons
       sortedNumbers.add(80);
       sortedNumbers.remove(50); // supprimer la valeur 50
        
       IO.println(sortedNumbers);

       if(sortedNumbers.contains(50)){
        IO.println("50 est présent dans le treeSet");
       }

       // Pas de méthode get ni set, mais on peut itérer sur les valeurs de l'ensemble
       for (int number : sortedNumbers) {
            IO.println(number);
       }

       // Les maps
       // Création d'une map des départements de France (non ordonnés)
       Map<String, Integer> departments = new HashMap<>();

       // Stocker des valeurs dans la map des départemetns
       departments.put("Rhône", 69);
       departments.put("Ain", 1);
       departments.put("Aude", 11);

       IO.println(departments.get("Rhône")); // Afficher le numéro de département du Rhône
       IO.println(departments);

       // Vérifier des clés
       IO.println(departments.containsKey("Rhône")); // renvoie true car la clé "Rhône" existe
       // Vérification des valeurs
       IO.println(departments.containsValue(75)); // renvoie false car le numéro de département 75 n'existe pas dans la map
       
       // Création d'une map des villes ordonnées par nom de ville par ordre descendant (Z-A)
       Map<String, Integer> cities = new TreeMap<>(new Comparator<String>() {
        @Override
        public int compare(String o1, String o2){
            return o2.compareTo(o1);
        }
       });

       cities.put("Marseille", 13000);
       cities.put("Lyon", 69000);
       cities.put("Toulouse", 31000);
       cities.put("Montargis", null); // accepte les valeurs nulles (les clés doivent toujours un type non null)
       
       IO.println(cities.get("Lyon")); // afficher le code de la ville de Lyon
       IO.println(cities);

       // Lire toutes les valeurs d'une map
       for (Map.Entry entry : cities.entrySet()) {
            IO.println(entry.getKey() + " : " + entry.getValue());
       }
    }
}
