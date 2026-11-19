package leetcode.easy;

public class PalindromeNumber {

  static void main( String[] args ) {

    System.out.println( isPalindrome( -121 ) );
  }

  public static boolean isPalindrome( int x ) {

    String str = String.valueOf( x );

    for ( int i = 0, j = str.length() - 1; i < j; i++, j-- ) {
      if ( str.charAt( i ) != str.charAt( j ) ) {
        return false;
      }
    }
    return true;
  }
}
