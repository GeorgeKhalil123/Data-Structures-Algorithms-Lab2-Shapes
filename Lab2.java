package edu.monmouth.lab2;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Lab2 {

	public static void main(String[] args) {
		// verify 1 cmd line arg is present
		final int REQUIREDARGS=1, BADARGS=1, BADREDIRECT=2;
		if(args.length != REQUIREDARGS) {
    		System.err.println("Give the name of a log file");
    		System.exit(BADARGS);
		}
		// redirect stdout & stderr to smd line arg
    		try {
      			PrintStream redirectStream = new PrintStream(args[0]);
        		System.setOut(redirectStream);
        		System.setErr(redirectStream);
        	} catch(FileNotFoundException ioe) {
        		System.err.println("Cannot redirect stderr and stdout " + ioe.getMessage());
        		ioe.printStackTrace();
        		System.exit(BADREDIRECT);
        	}
    		
    	
		Circle c1 = new Circle("c1", 100);
		Circle c2 = new Circle("c2", 2);
		Circle c3 = new Circle("c3", 30);
		Circle c4 = new Circle("c4", 408);
		Circle c5 = new Circle("c5", 5);
		Circle c6 = new Circle("c3", 5);
		Circle c7 = new Circle("c4", 8);
		Rectangle r1 = new Rectangle("r1", 10, 12);
		Rectangle r3 = new Rectangle("r3", 3, 3);
		Rectangle r4 = new Rectangle("r4", 4, 32);
		Rectangle r5 = new Rectangle("r5", 5, 1); 
		Rectangle r0 = new Rectangle("r0", 10, 12);
		Rectangle r2 = new Rectangle("r2", 2, 20);
		
		// create List that houses Circle objects
		List<Circle> circles = new ArrayList<>();
		// insert Circle objects into List
		circles.add(c1);
		circles.add(c2);
		circles.add(c3);
		circles.add(c4);
		circles.add(c5);
		circles.add(c6);
		circles.add(c7);
		
		// iterate thru List 3 ways
		// for each loop
		System.out.println("\nPrinting circles using an enhanced for loop: ");
		for(Circle c : circles)
			System.out.println(c);
		// iterator
		System.out.println("\nPrinting circles using an iterator: ");
		Iterator<Circle> it = circles.iterator();
		while(it.hasNext())
		{
			Circle c = it.next();
			System.out.println(c);
		}
		// using size() and get()
		System.out.println("\nPrinting circles using a size() and get(): ");
		for(int i = 0; i < circles.size();i++)
			System.out.println(circles.get(i));
		// sort List
		Collections.sort(circles);
		// iterate thru List verifying Circle objects are in ascending order
		System.out.println("\nPrinting sorted circles:");
		for(Circle c : circles)
			System.out.println(c);
		

		// create List that houses Rectangle objects
		List<Rectangle> recs = new ArrayList<>();
		// insert Rectangle objects into List
		recs.add(r1);
		recs.add(r3);
		recs.add(r4);
		recs.add(r5);
		recs.add(r0);
		recs.add(r2);
	
		// iterate thru List 3 ways
		System.out.println("\nPrinting rectangles using an enhanced for loop: ");
		for(Rectangle r: recs)
			System.out.println(r);
		// iterator
		System.out.println("\nPrinting rectangles using an iterator: ");
		Iterator<Rectangle> it2 = recs.iterator();
		while(it2.hasNext())
		{
			Rectangle r = it2.next();
			System.out.println(r);
		}
		// using size() and get()
		System.out.println("\nPrinting rectangles using size() and get(): ");
		for(int i = 0; i < recs.size();i++)
			System.out.println(recs.get(i));
		// sort List
		Collections.sort(recs);
		// iterate thru List verifying Rectangle objects are in ascending order
		System.out.println("\nPrinting sorted rectangles: ");
		for(Rectangle r: recs)
			System.out.println(r);
		
		
		Circle findThisCircle = new Circle("cx", 98);
		Rectangle findThisRectangle = new Rectangle("r4", 4, 4);
		
		// using binary search algo, search their respective Lists
		int circleFound = Collections.binarySearch(circles,findThisCircle);
		int rectangleFound = Collections.binarySearch(recs,findThisRectangle);
		// print out if they are found
		if(circleFound<0)
			System.out.println("Circle was not found");
		else
			System.out.println("Circle was found");
		if(rectangleFound<0)
			System.out.println("Rectangle was not found");
		else
			System.out.println("Rectangle was found");
	}

}
