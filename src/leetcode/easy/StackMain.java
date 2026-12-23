package leetcode.easy;

public class StackMain {

  void main( String[] args ) {

    StackWith1Queue stack = new StackWith1Queue();

    String commands = "MyStack push push push print pop pop push push print";
    String numbers = "1 2 3 6 7";

    String[] stringArray = commands.trim()
                                   .split( "\\s+" );

    String[] intArray = numbers.trim()
                               .split( "\\s+" );

    try {

      for ( int i = 0; i < intArray.length; i++ ) {
        //  intArray[i] = Integer.parseInt( ints[i] );
        if ( intArray[i] == null ) {
          intArray[i] = String.valueOf( 0 );
        }
        //int number = Integer.parseInt( intArray[i] );
        Integer integer = Integer.parseInt( intArray[i] );

        // numbers.add( Integer.parseInt( intArray[i] ) );

      }
    }
    catch ( NumberFormatException ex ) {
      ex.printStackTrace();
    }

    int j = 0;
    for ( String command : stringArray ) {

      switch ( command ) {

        case "MyStack" -> {
          stack = new StackWith1Queue();
          System.out.println( "Stack created " );
        }

        case "push" -> {
          int num = Integer.parseInt( intArray[j++] );
          stack.push( num );
          System.out.println( " push " + num );
        }

        case "top" -> System.out.print( " top: " + stack.top() );

        case "pop" -> System.out.print( " pop: " + stack.pop() );

        case "empty" -> System.out.print( " empty: " + stack.empty() );

        case "peek" -> System.out.print( " peek: " + stack.peek() );

        case "size" -> System.out.print( " size: " + stack.size() );

        case "print" -> stack.print();

        default -> System.out.print( "Unknown command for stack " + command );

      }
    }

  }
}


