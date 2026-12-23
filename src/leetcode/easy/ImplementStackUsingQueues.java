package leetcode.easy;

import java.util.*;

public class ImplementStackUsingQueues {

  //String nums;
  //static String[] stringArray;
  //String[][] intArray;

  static void main( String[] args ) throws NumberFormatException {

    // TODO fix all methods and deal with 'null' cases

    MyStack stack = new MyStack();

    /* Scanner for entering custom commands and lists of numbers */

    // System.out.println( "Enter commands\n" );
    // Scanner in = new Scanner( System.in );
    // String string = in.nextLine();

    String string = "MyStack push push top pop empty";
    String[] stringArray = string.trim()
                                 .split( "\\s+" );

    String nums = "null 1 2 null null null";
    String[] intArray = nums.trim()
                            .split( "\\s+" );

    // System.out.println( "Enter numbers" );
    // String[] ints = in.nextLine().split( " " );

    ArrayList<Integer> ints = new ArrayList<>();
    //  int[] intArray = new int[intArray.length];

    try {

      for ( int i = 0; i < intArray.length; i++ ) {
        //  intArray[i] = Integer.parseInt( ints[i] );
        if ( intArray[i] == null ) {
          intArray[i] = String.valueOf( 0 );
        }
        //int number = Integer.parseInt( intArray[i] );
        Integer integer = Integer.parseInt( intArray[i] );

        ints.add( Integer.parseInt( intArray[i] ) );

      }
    }
    catch ( NumberFormatException ex ) {
      ex.printStackTrace();
    }

    int j = 0;
    for ( String command : stringArray ) {

      switch ( command ) {

        case "MyStack" -> {
          stack = new MyStack();
          System.out.println( "Stack created" );
        }

        case "push" -> {
          int num = Integer.parseInt( intArray[j++] );
          stack.push( num );
          System.out.print( " push " + num );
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
    stack.print();
    stack.push( 3 );
    stack.print();
  }
}

class MyStack {

  private final LinkedList<Integer> stack;

  public MyStack() {

    stack = new LinkedList<>();
  }

  public void push( int x ) {

    stack.push( x );
  }

  public int size() {

    return stack.size();
  }

  public boolean empty() {

    return stack.isEmpty();
  }

  public int pop() {

    return stack.pop();
  }

  public int top() {

    return stack.peekFirst();
  }

  public int peek() {

    return stack.peek();
  }

  public void print() {

    System.out.print( "Printing stack: " );
    Iterator<Integer> stackIter = stack.iterator();

    while ( stackIter.hasNext() ) {
      System.out.print( stackIter.next() + " " );
    }
  }
}

class StackWith1Queue {

  private final Queue<Integer> queue;

  // Implementation with one queue for the 'challenge'
  public StackWith1Queue() {

    queue = new ArrayDeque<>();

  }

  public void push( int x ) {

    int size = queue.size();
    queue.offer( x );

    // reverse the queue
    for ( int i = 0; i < queue.size(); i++ ) {
      queue.offer( queue.remove() );
    }
  }

  public int pop() {

    return queue.poll();
  }

  public boolean top() {

    return queue.remove( queue.size() - 1 );
  }

  public boolean empty() {

    return queue.isEmpty();
  }

  public int size() {

    return queue.size();
  }

  public int peek() {

    return queue.element();
  }

  public void print() {

    Iterator<Integer> stackIter = queue.iterator();

    while ( stackIter.hasNext() ) {
      System.out.print( stackIter.next() + " " );
    }
  }

} // end class ImplementStackUsingQueues