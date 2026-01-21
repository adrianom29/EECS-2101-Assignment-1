/***********************************
* EECS2011 - Assignment 1
* File name: AnotherListMain.java
* Author: U. T. Nguyen 
************************************/

public class AnotherListMain {

    public static void main(String[] args) {
	AnotherListDeque q = new AnotherListDeque();
	int i, first, last;
		
	q.insertFirst(5);
	System.out.println("first = " + q.getFirst()); //5
	System.out.println("last = " + q.getLast()); //5
	q.printDeque();		// 5
	
	System.out.println("remove first = " + q.removeFirst()); //5
	q.printDeque();		// nothing printed
	
	q.insertLast(10);
	System.out.println("first = " + q.getFirst()); //10
	System.out.println("last = " + q.getLast()); //10
	q.printDeque();		// 10
	
	q.insertFirst(15);
	System.out.println("first = " + q.getFirst()); //15
	System.out.println("last = " + q.getLast());  //10
	q.printDeque();		// 15 10
	System.out.println("remove first = " + q.removeFirst()); //15
	q.printDeque();		// 10
	System.out.println("remove last = " + q.removeLast());	//10
	q.printDeque();		// nothing printed
	
	q.insertFirst(1);
	q.insertFirst(2);
	q.insertFirst(3);
	System.out.println("first = " + q.getFirst());	//3
	q.printDeque();		// 3 2 1
	q.insertLast(4);
	q.insertLast(5);
	q.insertLast(6);
	System.out.println("last = " + q.getLast());	//6
	q.printDeque();		// 3 2 1 4 5 6
	System.out.println("remove first = " + q.removeFirst()); //3
	q.printDeque();		// 2 1 4 5 6
	System.out.println("remove last = " + q.removeLast());	//6
	q.printDeque();		// 2 1 4 5
	
	for ( i = 1; i <= 3; i++ ) {
	   q.insertFirst( i * 10 );
	   q.insertLast( i * 100 );
	}
	q.printDeque();		// 30 20 10 2 1 4 5 100 200 300
	
	for ( i = 1; i <= 5; i++ ) {
	   first = q.removeFirst();
	   last = q.removeLast();
	   q.printDeque();	
	}
	
	try {
	   System.out.println("first = " + q.getFirst());
	} catch ( EmptyDequeException e ) {
	   System.out.println( e );	
	}
	
	System.out.println("Program ends.");    
    } //end main
} // end class
