/***********************************
* EECS2011 - Assignment 1
* File name: AnotherListDeque.java
* Author: Mancuso, Adriano
* Email: am2906@my.yorku.ca
* EECS username: am2906 
************************************/


public class AnotherListDeque {

   protected DNode head, tail;  // head and tail contain actual data (int)

   protected int size;    // number of elements

   public AnotherListDeque(){     // constructor: initialize an empty deque
      head = tail = null;
      size = 0;
   }


    /**
     * Display the content of the deque
     *
     */
    public void printDeque( ){
      System.out.print( "Deque = " );
      for ( DNode p = head; p != null; p = p.getNext()){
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
    public int size( ) {
        // COMPLETE THIS METHOD

      return size;   // replace this line with your code
    }


    /**
     * Returns true if this collection is empty.
     * @return true if this collection is empty.
     */ 
    public boolean isEmpty( ) {
    	// COMPLETE THIS METHOD

      return size == 0;   // replace this line with your code
    }


    /**
     * Returns the first element of the deque
     * 
     */
    public int getFirst( ) throws EmptyDequeException {
    	// COMPLETE THIS METHOD     
      try {
          return head.getElement();   // replace this line with your code  
      } catch (Exception e) {
        throw new EmptyDequeException("Empty Deque!");
      }       
    }


    /**
     * Returns the last element of the deque
     * 
     */
    public int getLast( ) throws EmptyDequeException {
    	// COMPLETE THIS METHOD   
      
      try {
          return tail.getElement();   // replace this line with your code  
      } catch (Exception e) {
        throw new EmptyDequeException("Empty Deque!");
      }
    }


    /**
     * Inserts e at the beginning (as the first element) of the deque
     * 
     */
    public void insertFirst( int e ) {
    	// COMPLETE THIS METHOD 
      DNode newNode = new DNode(e, null, null);
      if (isEmpty()){
        head = newNode;
        tail = newNode;
      }
      else{
        newNode.setNext(head);
        head.setPrev(newNode);
        head = newNode;
      }
      size++;
    }


    /**
     * Inserts e at the end (as the last element) of the deque
     * 
     */
    public void insertLast( int e ) {
    	// COMPLETE THIS METHOD  
      DNode newNode = new DNode(e, null, null);
      if (isEmpty()){
        head = newNode;
        tail = newNode;
      }
      else{
        newNode.setPrev(tail);
        tail.setNext(newNode);
        tail = newNode;
      }
      size++;
    }


    /**
     * Removes and returns the first element of the deque
     * 
     */
    public int removeFirst( ) throws EmptyDequeException {
    	// COMPLETE THIS METHOD	
      if (isEmpty()){
        throw new EmptyDequeException("Empty Deque!");
      }
      int first = head.element;
      if (head == tail){
        head = null;
        tail = null;
      }
      else{
        head = head.getNext();
        head.setPrev(null);
      }
      size--;
      return first;
    }


    /**
     * Removes and returns the last element of the deque
     * 
     */
    public int removeLast( ) throws EmptyDequeException {
    	// COMPLETE THIS METHOD		
      if (isEmpty()){
        throw new EmptyDequeException("Empty Deque!");
      }
      int last = tail.element;
      if (tail == head){
        tail = null;
        head = null;
      }
      else{
        tail = tail.getPrev();
        tail.setNext(null);
      }
      size--;
      return last;
    }


} // end class

