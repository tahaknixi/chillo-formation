import tech.taha.services.Calculatrice;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println ("quel operation voulez vous effectuer");
        System.out.println ("pour addition tapper 1 ");
        System.out.println ("pour produit tapper 2 ");
        System.out.println ("pour modulo tapper 3 ");
        String operation= bufferedReader.readLine();

        System.out.println ("saisir un first entier");
        int numberone = Integer.parseInt(bufferedReader.readLine());

        System.out.println ("saisir un second entier");
        int numbertwo = Integer.parseInt(bufferedReader.readLine());


        Calculatrice calculatrice = new Calculatrice();
        int resultat = calculatrice.operations (numberone, numbertwo, operation);
        System.out.println( resultat);



    }


}

