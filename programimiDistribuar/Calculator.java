package programimiDistribuar;

public class Calculator implements Runnable {

private int number;

public Calculator(int number) {
this.number = number;

}

public void run() { // Override run()
for (int i = 1; i <= 10; i++){

System.out.printf("%s: %d * %d = %d\n",
Thread.currentThread().getName(),

number,i,i*number);
}}
public static void main(String[] args) {

	//Launch 10 threads that make the operation with different number


	for (int i=1; i <= 10; i++){

	Calculator calculator = new Calculator(i);
	Thread thread = new Thread(calculator);
	thread.start();

	}}}