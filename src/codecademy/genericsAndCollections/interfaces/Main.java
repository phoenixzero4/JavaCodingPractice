package codecademy.genericsAndCollections.interfaces;

public class Main {

  static void main( String[] args ) {

    int myNumber = 24;
    String bookName = "Hello Book!";

    Retriever<Integer> containerRetriever = new Container<>( myNumber );
    Retriever<String> bookRetriever = new Container<>( bookName );

    System.out.println( containerRetriever.retrieveData() );
    System.out.println( bookRetriever.retrieveData() );
  }

}
