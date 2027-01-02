package leetcode.easy;

import java.util.Scanner;

/**
 * Phoenix
 * January 2, 2027
 * <p>
 * LeetCode #278 - First Bad Version
 * <p>
 * Algorithm: Binary Search
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class FirstBadVersion {

  private static int bad;
  private static int apiCalls = 0;

  static void main() {

    Scanner in = new Scanner( System.in );

    System.out.print( "Enter the number of versions: " );
    int n = in.nextInt();

    System.out.print( "Enter the first bad version: " );
    bad = in.nextInt();

    in.close();

    if ( n < 1 || bad < 1 || bad > n ) {
      System.out.println( "Invalid version numbers." );
      return;
    }

    int result = firstBadVersion( n );

    System.out.println( "\nFirst bad version: " + result );
    System.out.println( "Total API calls: " + apiCalls );
  }

  public static int firstBadVersion( int n ) {

    int left = 1;
    int right = n;

    while ( left < right ) {

      int mid = left + ( right - left ) / 2;

      System.out.println( "Left: " + left + " | Right: " + right + " | Mid: " + mid );

      if ( isBadVersion( mid ) ) {

        right = mid;

      }
      else {

        left = mid + 1;
      }
    }

    return left;
  }

  // Simulates the LeetCode API
  private static boolean isBadVersion( int version ) {

    apiCalls++;

    return version >= bad;
  }
}