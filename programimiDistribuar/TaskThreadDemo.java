package programimiDistribuar;

import javax.swing.*;
import java.io.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class TaskThreadDemo {
	  public static void main(String[] args) {
//		  JFrame frame = new JFrame("Thread Output");
//	        frame.setSize(500, 400);
//	        
//
//	     
//	        JTextArea textArea = new JTextArea();
//	        
//	        JScrollPane scrollPane = new JScrollPane(textArea);
//	        PrintStream printStream = new PrintStream(new TextAreaOutputStream(textArea));
//	        System.setOut(printStream);
//	        System.setErr(printStream);
//
//	        frame.add(scrollPane);
//	        frame.setVisible(true);
		   
		  //ExecutorService executor = Executors.newCachedThreadPool();  
		 // ExecutorService executor = Executors.newFixedThreadPool(1);
		  	ExecutorService executor = Executors.newFixedThreadPool(3); 
		  	
		  	// Submit runnable tasks to the executor
		 	executor.execute(new PrintChar('a', 100));
		  	executor.execute(new PrintChar('b', 100));
		  	executor.execute(new PrintNum(100));
		  
		  	// Shut down the executor
		  	executor.shutdown();

	        
	    // Create tasks
//	    Runnable printA = new PrintChar('a', 100);
//	    Runnable printB = new PrintChar('b', 100);
//	    Runnable print100 = new PrintNum(100);
//
//	    // Create threads
//	    Thread thread1 = new Thread(printA);
//	    Thread thread2 = new Thread(printB);
//	    Thread thread3 = new Thread(print100);
//
//	    // Start threads
//	    thread1.start();
//	    thread2.start();
//	    thread3.start();
	  }
	}
