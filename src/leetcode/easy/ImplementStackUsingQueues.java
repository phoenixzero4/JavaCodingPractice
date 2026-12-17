package leetcode.easy;

import java.util.LinkedList;

public class ImplementStackUsingQueues {

  //  Queue<Integer> one = new Queue<Integer>() {
  //    @Override
  //    public boolean add( Integer integer ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public boolean offer( Integer integer ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public Integer remove() {
  //
  //      return 0;
  //    }
  //
  //    @Override
  //    public Integer poll() {
  //
  //      return 0;
  //    }
  //
  //    @Override
  //    public Integer element() {
  //
  //      return 0;
  //    }
  //
  //    @Override
  //    public Integer peek() {
  //
  //      return 0;
  //    }
  //
  //    @Override
  //    public int size() {
  //
  //      return 0;
  //    }
  //
  //    @Override
  //    public boolean isEmpty() {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public boolean contains( Object o ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public Iterator<Integer> iterator() {
  //
  //      return null;
  //    }
  //
  //    @Override
  //    public Object[] toArray() {
  //
  //      return new Object[0];
  //    }
  //
  //    @Override
  //    public <T> T[] toArray( T[] a ) {
  //
  //      return null;
  //    }
  //
  //    @Override
  //    public boolean remove( Object o ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public boolean containsAll( Collection<?> c ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public boolean addAll( Collection<? extends Integer> c ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public boolean removeAll( Collection<?> c ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public boolean retainAll( Collection<?> c ) {
  //
  //      return false;
  //    }
  //
  //    @Override
  //    public void clear() {
  //
  //    }
  //  };

  static void main( String[] args ) {

    MyStack stack = new MyStack();
    stack.push( 9 );
    stack.push( 7 );
    stack.push( 5 );
    stack.push( 2 );
    stack.push( 1 );

    stack.print();

  }

  static class MyStack {

    LinkedList<Integer> stack;

    public MyStack() {

      stack = new LinkedList<>();

    }

    public void push( int x ) {

      this.stack.push( x );
    }

    public int pop() {

      return stack.getFirst();
    }

    public int top() {

      return stack.peekFirst();
    }

    public boolean empty() {

      return stack.isEmpty();
    }

    public int size() {

      return stack.size();
    }

    public void print() {

      while ( !stack.isEmpty() ) {
        System.out.println( stack.pop() );
      }
    }
  }

} // end class ImplementStackUsingQueues