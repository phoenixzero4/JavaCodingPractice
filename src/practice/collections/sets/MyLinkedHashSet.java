package practice.collections.sets;

import java.util.Collections;
import java.util.Set;

public class MyLinkedHashSet {
  private static final Integer[] SAMPLE_VALUES = { 100, 200, 3 };

  static void main( String[] args ) {

    Set<Integer> linkedHashSet = new java.util.LinkedHashSet<>();

    Collections.addAll( linkedHashSet, SAMPLE_VALUES );

    System.out.println( linkedHashSet );
  }
}
