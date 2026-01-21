/***********************************
* EECS2011 - Assignment 1
* File name: AnotherListDeque.java
* Author: Mancuso, Adriano
* Email: am2906@my.yorku.ca
* EECS username: am2906
************************************/


public class ListDeque {

   protected DNode header, trailer;  // dummy nodes

   protected int size;    // number of elements

   public ListDeque(){     // constructor: initialize an empty deque
      header = new DNode( 0, null, null );
      trailer = new DNode( 0, null, null );
      header.setNext(trailer);  // make header point to trailer
      trailer.setPrev(header);  // make trailer point to header
      size = 0;
   }

    /**
     * Display the content of the deque
     *
     */
    public void printDeque(){
      System.out.print( "Deque = " );
      for ( DNode p = header.getNext(); p != trailer; p = p.getNext() ){
        System.out.print( p.getElement() + " " );
      }
          
      System.out.println();
    }

   // ***************************************
   // DO NOT MODIFY THE CODE ABOVE THIS LINE.
   // ADD YOUR CODE BELOW THIS LINE.
   //
   // ***************************************

   /**
     * Returns the number of items in this collection.
     * @return the number of items in this collection.
     */
    public int size( ){
        // COMPLETE THIS METHOD

      return size;   // replace this line with your code
    }


    /**
     * Returns true if this collection is empty.
     * @return true if this collection is empty.
     */ 
    public boolean isEmpty( ){
    	// COMPLETE THIS METHOD

      return size == 0;   // replace this line with your code
    }

    /**
     * Returns the first element of the deque
     * 
     */
    public int getFirst( ) throws EmptyDequeException{
    	// COMPLETE THIS METHOD     
      
      if (isEmpty()){
        throw new EmptyDequeException("Empty Deque!");
      }

      return header.getNext().getElement();   // replace this line with your code       
    }

    /**
     * Returns the last element of the deque
     * 
     */
    public int getLast( ) throws EmptyDequeException{
    	// COMPLETE THIS METHOD   

      if (isEmpty()){
        throw new EmptyDequeException("Empty Deque!");
      }

      return trailer.getPrev().getElement();   // replace this line with your code         
    }

    /**
     * Inserts e at the beginning (as the first element) of the deque
     * 
     */
    public void insertFirst( int e ){
    	// COMPLETE THIS METHOD  
      DNode first = new DNode(e, header, header.next);
      if (size == 0){
        trailer.setPrev(first);
      }
      header.setNext(first);
      first.getNext().setPrev(first);
      size++;
      
    }


    /**
     * Inserts e at the end (as the last element) of the deque
     * 
     */
    public void insertLast( int e ){
    	// COMPLETE THIS METHOD   
      DNode last = new DNode(e, trailer.prev, trailer);
      if (size == 0){
        header.setNext(last);
      }
      trailer.setPrev(last);
      last.getPrev().setNext(last);
      size++;
    }


    /**
     * Removes and returns the first element of the deque
     * 
     */
    public int removeFirst( ) throws EmptyDequeException{
    	// COMPLETE THIS METHOD	

      if (isEmpty()){
        throw new EmptyDequeException("Empty Deque!");
      }
      int first = header.getNext().getElement();
      header.getNext().getNext().setPrev(header);
      header.setNext(header.getNext().getNext());
      
      size--;
      return first;   // replace this line with your code	
    }


    /**
     * Removes and returns the last element of the deque
     * 
     */
    public int removeLast( ) throws EmptyDequeException{
    	// COMPLETE THIS METHOD		

      if (isEmpty()){
        throw new EmptyDequeException("Empty Deque!");
      }
      int last = trailer.getPrev().getElement();
      trailer.getPrev().getPrev().setNext(trailer);
      trailer.setPrev(trailer.getPrev().getPrev());
      
      size--;
      return last;   // replace this line with your code
    }


} // end class

