package leetcode.easy;

public class StackMain {

  void main( String[] args ) {

    ImplementStackUsingQueues stackOwner = new ImplementStackUsingQueues();
    ImplementStackUsingQueues.MyStack stack = stackOwner.new MyStack();

    String commands = "MyStack push push push print pop pop push push print";
    String numbers = "1 2 3 6 7";

    String[] stringArray = commands.trim()
                                   .split( "\\s+" );

    String[] intArray = numbers.trim()
                               .split( "\\s+" );

    int[] ints = new int[numbers.length()];

    try {

      for ( int i = 0; i < intArray.length; i++ ) {
        if ( intArray[i] == "null" ) {
          ints[i] = 0;
        }
        int number = Integer.parseInt( intArray[i] );
        ints[i] = number;

      }
    }
    catch ( NumberFormatException ex ) {
      ex.printStackTrace();
    }

    int j = 0;
    for ( String command : stringArray ) {

      switch ( command ) {

        case "MyStack" -> {
          stack = stackOwner.new MyStack();
          System.out.println( "Stack created with ArrayDeque" );
        }

        case "push" -> {
          int num = ints[j++];
          stack.push( num );

          System.out.print( "push " + num + "\n" );
        }

        case "top" -> System.out.print( "top: " + stack.top() );

        case "pop" -> System.out.print( "pop: " + stack.pop() + "\n" );

        case "empty" -> System.out.print( "empty: " + stack.empty() );

        case "peek" -> System.out.print( "peek: " + stack.peek() );

        case "size" -> System.out.print( "size: " + stack.size() );

        case "print" -> stack.print();

        default -> System.out.print( "Unknown command for stack " + command );

      }
    }

  }
}


