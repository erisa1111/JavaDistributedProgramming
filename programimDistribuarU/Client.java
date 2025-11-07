package programimDistribuarU;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.util.Scanner;

public class Client {

	public static void main(String[] args) {
		
		
		try {
			ObjectOutputStream to;
			ObjectInputStream from;
			Socket sucker = new Socket("192.168.59.147",9010);
			to = new ObjectOutputStream(sucker.getOutputStream());
			from = new ObjectInputStream(sucker.getInputStream());
			Scanner s = new Scanner(System.in);
			
			    String emri = s.nextLine();
			    String qyteti = s.nextLine();
			    String zip = s.nextLine();
			    StudentAddress a = new StudentAddress(emri,qyteti,zip);
			    to.writeObject(a);
			    System.out.println(a);
			
			    System.out.println(from.readUTF());
			
			
		}catch(Exception e) {
			
		}
		}

	}
class StudentAddress implements Serializable{
	
	String name, city, zip;
	
	public StudentAddress(String name,String city, String zip) {
		this.name=name;
		this.city=city;
		this.zip=zip;
	}
	
}


