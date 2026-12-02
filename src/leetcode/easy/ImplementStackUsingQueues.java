package leetcode.easy;

import java.util.LinkedList;
import java.util.Scanner;

/**
 * Phoenix 11/2/2026
 **/
/*
#225 Implement Stack Using Queues

Implement a LIFO stack using only 2 queues.
The stack should support all the functions of a normal stack - push, pop, top, and empty.
 */

// TODO complete this when I can keep my eyes open, lol
public class ImplementStackUsingQueues {

  //  public static LinkedList<Integer> q;
  int element;

  // Todo complete this data structure
  // leetcode - https://leetcode.com/problems/implement-stack-using-queues/description/

  static void main( String[] args ) {

    Scanner in = new Scanner( System.in );

    for ( int i = 0; i <= 2; i++ ) {
      // creates a stack and contains commands
      String[] stringArray = in.nextLine()
                               .split( " " );

      // should contain integers corresponding to the commands in the StringArray
      String[] array = in.nextLine()
                         .split( " " );

      int[] intArray = new int[array.length];

      int index = 0;

      for ( int k = 0; k < array.length; k++ ) {
        String command = stringArray[k];

        try {
          int x = Integer.parseInt( array[k] );

          //    MyStack<Integer> myStack = new LinkedList<>();

          switch ( command ) {
            case "push":
              myStack.push( Integer.parseInt( array[k] ) );
              break;

          }
          intArray[index++] = x;
        }
        catch ( NumberFormatException ex ) {
          System.err.println( stringArray[k] + " is not an integer" );
        }
      }
    }
  }

  class MyStack<I extends Number> {

    public MyStack() {

      new MyStack<Integer>();
    }

    public MyStack( int element ) {

      LinkedList<Integer> myStack = new LinkedList<Integer>();
      myStack.addFirst( element );
    }

    public void push( int x ) {

      LinkedList<Integer> myStack;
      //     myStack.push( x );
    }

    public int pop() {

      //TODO complete method pop
      //  return myStack.();
    }

    public int top() {

      //   return myStack.indexOf( 0 );
    }

    public boolean empty() {

      return myStack.isEmpty();
    }

    public int size() {

      return myStack.size();
    }

  }
}

