package leetcode.easy;

import java.util.*;

public class ImplementStackUsingQueues {

  static void main( String[] args ) {

    MyStack stack = new MyStack();

    // System.out.println( "Enter commands" );
    // Scanner in = new Scanner( System.in );
    // String string = in.nextLine();

    String string = "MyStack push push top pop empty";
    String[] stringArray = string.trim()
                                 .split( "\\s+" );

    String nums = " 1 2   ";
    String[] intArray = nums.trim()
                            .split( "\\s+" );

    // System.out.println( "Enter numbers" );
    // String[] nums = in.nextLine().split( " " );

    ArrayList<Integer> ints = new ArrayList<>();
    //  int[] intArray = new int[nums.length];

    for ( int i = 0; i < intArray.length; i++ ) {
      //  intArray[i] = Integer.parseInt( nums[i] );
      try {
        ints.add( Integer.parseInt( intArray[i] ) );

      }
      catch ( NumberFormatException ex ) {
        System.err.println( intArray[i] );
      }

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
          System.out.println( "push " + num );
        }

        case "top" -> {
          System.out.println( "top: " + stack.top() );
        }

        case "pop" -> {
          System.out.println( "pop: " + stack.pop() );
        }

        case "empty" -> {
          System.out.println( "empty: " + stack.empty() );
        }

        case "peek" -> {
          System.out.println( "peek: " + stack.peek() );
        }

        case "size" -> {
          System.out.println( "size: " + stack.size() );
        }

        case "print" -> {
          stack.print();
        }

        default -> {
          System.out.println( "Unknown command for stack " + command );
        }
      }
    }
    stack.print();
    stack.push( 3 );
    stack.print();
  }

  static class MyStack {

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
      System.out.println();
    }
  }

  static class MyStackWithOneQueue {

    private final Queue<Integer> queue;

    // Implementation with one queue for the 'challenge'
    public MyStackWithOneQueue() {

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

      return queue.remove();
    }

    public int top() {

      return queue.element();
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
  }

} // end class ImplementStackUsingQueues