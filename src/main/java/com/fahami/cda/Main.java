package com.fahami.cda;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import com.fahami.cda.rectangle.Rectangle;

public class Main {
    public static void main(String[] args) {
        // Exercice 2
        System.out.println("Hello world!");
        
        int number = 2;
        String presentation = "Je m'appelle Jean";

        IO.println(increment(number));
        IO.println(number);

        IO.println(change(presentation));

        // Exercice 3
        Rectangle rectangle = new Rectangle();
        rectangle.setHeight(400);
        rectangle.setWidth(200);
        rectangle.surface(); // Calcuer l'aire du rectangle
        IO.println(rectangle.surface());

        modifyRectangle(rectangle, 100, 50);
        IO.println(rectangle.getHeight());
        IO.println(rectangle.getWidth());
    }

    public static int increment(int number){
        return ++number;
    }

    public static String change(String oldPresentation){
       return oldPresentation = "Je m'appelle Paul";
    }

    public static void modifyRectangle(Rectangle r, int height, int width){
        r.setHeight(height);
        r.setWidth(width);
    }
}
