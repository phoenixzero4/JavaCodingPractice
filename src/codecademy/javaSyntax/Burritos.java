package codecademy.javaSyntax;

/**
 * Phoenix
 * Nov 19 2026
 */

/**
 * PROBLEM DESCRIPTION
 *
 */

public class Burritoes {

  static void main( String[] args ) {

    System.out.println( getBurritoQuantity( 7 ) );

    System.out.println( hasLeftOverFunds( 10 ) );
    System.out.println( hasLeftOverFunds( 7 ) );
  }

  public static int getBurritoQuantity( int burritoCost ) {

    int budget = 4267;
    int numBurritos = 0;

    while ( budget >= burritoCost ) {
      numBurritos++;
      budget -= burritoCost;
    }

    return numBurritos;
  }

  public static boolean hasLeftOverFunds( int burritoCost ) {

    int budget = 100;
    int numBurritos = 0;

    while ( budget >= burritoCost ) {
      numBurritos++;
      budget -= burritoCost;
    }

    System.out.println( "Remaining budget: " + budget );

    return budget != 0;
  }

  public static int getBurritosSold(int lastOrderNumber){
    int totalBurritosSold = 0;
    
    return totalBurritosSold;
  }
}
