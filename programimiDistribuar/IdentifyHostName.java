package programimiDistribuar;

import java.net.*;


public class IdentifyHostName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int i = 0; i < args.length; i++) {
			try {
				InetAddress inetAddress = InetAddress.getByName(args[i]);
				String name= inetAddress.getHostName();
				String address = inetAddress.getHostAddress();
				System.out.println("Host name is: "+ name);
			    System.out.println("Host IP address is: "+ address);
				

			} catch (UnknownHostException ex) {
				System.err.println("Unknown host or IP address " + args[i]);
			}

		}

	}

}
