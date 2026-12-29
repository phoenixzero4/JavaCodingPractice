package leetcode.medium;

/* Given a string s, return the longest palindromic substring */

public class LongestPalindromicSubstring {

  static void main( String[] args ) {

    String str = "babad";
    StringBuilder sb = new StringBuilder( str );
    String reverse = sb.reverse()
                       .toString();
    String longestSub = str;

    System.out.println( longestPalindromicSubstring( longestSub ) );
    System.out.println( longestSubstring( longestSub ) );

  }

  public static String longestPalindromicSubstring( String s ) {

    int max = 0, maxSoFar = 0;
    String longest = "";

    for ( int i = 0; i < s.length(); i++ ) {

      for ( int j = i + 1; j <= s.length(); j++ ) {

        String sub = s.substring( i, j );

        if ( sub.length() > longest.length() && palindrome( sub ) ) {
          longest = sub;
        }
      }
    }

    return longest;
  }

  public static String longestSubstring( String s ) {

    if ( s == null || s.isEmpty() ) {
      return "";
    }

    int start = 0;
    int end = 0;

    for ( int i = 0; i < s.length(); i++ ) {

      int odd = expand( s, i, i );
      int even = expand( s, i, i + 1 );

      int length = Math.max( odd, even );

      if ( length > end - start + 1 ) {

        start = i - ( length - 1 ) / 2;
        end = i + length / 2;
      }
    }

    return s.substring( start, end + 1 );
  }

  public static boolean palindrome( String s ) {

    int left = 0;
    int right = s.length() - 1;

    while ( left < right ) {

      if ( s.charAt( left ) != s.charAt( right ) ) {
        return false;
      }

      left++;
      right--;
    }

    return true;
  }

  private static int expand( String s, int left, int right ) {

    while ( left >= 0 && right < s.length() && s.charAt( left ) == s.charAt( right ) ) {

      left--;
      right++;
    }

    return right - left - 1;
  }
}
