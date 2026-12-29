package leetcode.medium;

/**
 * Phoenix
 * 12/27/2026  Dec 27 2026
 * Leetcode Medium #7 'Reverse Integer'
 */

/* Given a signed 32-bit integer x, return x, with its digits reversed. If reversing x causes the
 value to go outside the signed 32-bit integer range [-2^31 (2147483647), 2^31 - 1 (-2147483648)],
 then return 0.

 The environment cannot store 64-bit integers (signed or unsigned)
 */

public class ReverseInteger {

  static void main( String[] args ) {

    int one = 123;
    int two = -123;
    int three = -2147483412;
    int tooBig = Integer.MAX_VALUE + 1;
    int tooSmall = Integer.MIN_VALUE - 1;

    System.out.println( reverse( one ) );
    System.out.println( reverse( two ) );
    System.out.println( reverse( three ) );
    System.out.println( reverse( tooBig ) );
    System.out.println( reverse( tooSmall ) );
  }

  public static int reverse( int num ) {

    boolean negative = num < 0;

    String s = String.valueOf( num );
    if ( negative ) {
      s = s.substring( 1 ); // Remove '-'
    }

    String reversed = new StringBuilder( s ).reverse()
                                            .toString();

    if ( exceedsMax( reversed ) ) {
      if ( negative ) {
        System.err.print( "-" + reversed + " is less than " + Integer.MIN_VALUE + "\n" );
      }
      else {
        System.err.print( reversed + " is greater than " + Integer.MAX_VALUE + "\n" );
      }
      return 0;
    }

    int x = Integer.parseInt( reversed );
    return negative ? -x : x;
  }

  public static boolean exceedsMax( String s ) {

    int i = 0;

    // Strip any leading zeros
    while ( i < s.length() - 1 && s.charAt( i ) == '0' ) {
      i++;
    }

    String sub = s.substring( i );
    String max = "2147483647"; // Integer.MAX_VALUE

    if ( sub.length() != max.length() ) {
      return sub.length() > max.length();
    }

    return sub.compareTo( max ) > 0;
  }
}
