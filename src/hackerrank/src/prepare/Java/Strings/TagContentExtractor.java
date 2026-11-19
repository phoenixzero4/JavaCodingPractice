package hackerrank.src.prepare.Java.Strings;

import java.util.Scanner;

public class TagContentExtractor {

  static void main( String[] ignoredArgs ) {

    Scanner in = new Scanner( System.in );
    System.out.println( "Enter the number of lines: " );

    int testCases = Integer.parseInt( in.nextLine() );

    while ( testCases > 0 ) {
      String line = in.nextLine();
      System.out.println();
      System.out.println( line );
      testCases--;
    }

    in.close();
  }
}