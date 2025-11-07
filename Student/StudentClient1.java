package Student;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class StudentClient1 {
	public static void main() {

		ObjectOutputStream outputToServer;
		StudentClass student;
		try {
		    Socket socket = new Socket("localhost", 8050);
		    Scanner scanner = new Scanner (System.in);
		    
		    System.out.print("Enter your name: ");
		    String name = scanner.nextLine();
		    
		    System.out.print("Enter your surname: ");
		    String surname = scanner.nextLine();
		    
		    System.out.print("Enter your age: ");
		    int age = scanner.nextInt();
		    
		    System.out.println("Enter your ID:");
		    String ID= scanner.nextLine();
		    
		    student = new StudentClass(name, surname, age, ID);
		    
		    outputToServer = new ObjectOutputStream(socket.getOutputStream());
		    outputToServer.writeObject(student);
		    
		    
		}
		catch(IOException ex) {
			System.err.println(ex);
		}
		
	}

}
