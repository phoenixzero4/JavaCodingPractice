package codecademy.javaSyntax;

/**
 * Phoenix
 * Nov 19 2026
 */

/**
 * PROBLEM DESCRIPTION
 *
 */

public class Burritos {

  static void main( String[] args ) {

    System.out.println( getBurritoQuantity( 7 ) );

    System.out.println( hasLeftOverFunds( 10 ) );
    System.out.println( hasLeftOverFunds( 7 ) );

    System.out.println( "Total burritos sold " + getBurritosSold( 548 ) );

    System.out.println( getNumDivisibleOrders( 18 ) );

    System.out.println( getTip( 0 ) );
    System.out.println( getTip( 64 ) );
    System.out.println( getTip( 374 ) );

    System.out.println( getReverseBudget( 819287624 ) );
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

  public static int getBurritosSold( int lastOrderNumber ) {

    int totalBurritosSold = 0;

    for ( int i = 0; i <= lastOrderNumber; i++ ) {
      totalBurritosSold += i;
    }
    return totalBurritosSold;
  }

  public static int getNumDivisibleOrders( int lastNumberOrder ) {

    int numDivisibleOrders = 0;

    for ( int i = 1; i <= lastNumberOrder; i++ ) {
      if ( i % 9 == 0 ) {
        numDivisibleOrders++;
      }
    }
    return numDivisibleOrders;
  }

  public static int getTip( int budget ) {

    int max = 0;
    int maxDigit = 0;

    while ( budget > 0 ) {
      maxDigit = budget % 10;
      budget /= 10;

      if ( maxDigit >= max ) {
        max = maxDigit;
        System.out.printf( "budget %d max %d maxDigit %d\n", budget, max, maxDigit );
      }
    }
    return max * 900;
  }

  public static int getReverseBudget( int budget ) {

    int reverseBudget = 0;

    String number = String.valueOf( budget );
    String[] numArray = number.split( "" );
    String reverseNumber = "";

    for ( int i = numArray.length - 1; i >= 0; i-- ) {
      reverseNumber += numArray[i];
    }
    reverseBudget = Integer.parseInt( reverseNumber );
    return reverseBudget;
  }
}
