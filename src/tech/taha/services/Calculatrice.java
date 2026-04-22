package tech.taha.services;

public class Calculatrice {
  public int operations (int numberone , int numbertwo, String operations){

    int resultat = 0 ;
    switch (operations) {
      case "1" -> resultat = addition(numberone, numbertwo);
      case "2" -> resultat= produit(numberone, numbertwo);
     default -> resultat= modulo(numberone, numbertwo);
    }
    return resultat;

  }

  public int addition( int numberone, int numbertwo){
    int resultat = numberone + numbertwo;
    return resultat;

  }

  public int produit (int numberone, int numbertwo){
    int resultat = numberone * numbertwo;
    return resultat;
  }
  public int modulo (int numberone, int numbertwo){
    int resultat = numberone % numbertwo;
    return resultat;
  }
    }



