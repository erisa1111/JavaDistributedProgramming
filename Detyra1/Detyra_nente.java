package Detyra1;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.TimeUnit;

public class Detyra_nente  {
	// kjo osht pjesa identike sikur te klasa e profes MaxProductNumerics

    public static double Function(int n, double A, double b, double q, double lambda, double x1, double x2) {
        double max = 0;
        double M = 0;
        for (int k1 = -n; k1 <= (n - 1); k1++) {
            for (int k2 = -n; k2 <= (n - 1); k2++) {
                M = b * Math.pow(n, b) * simpsonRule((double) k2 / n, (double) (k2 + 1) / n, 10000, b, k1, k2, n)
                        * 0.5 * (1.0 / (1 + q * Math.pow(A, (-lambda * (-k1 + n * Math.log(x1) + 1))))
                        - 1.0 / (1 + q * Math.pow(A, (-lambda * (-k1 + n * Math.log(x1) - 1)))))
                        * 0.5 * (1.0 / (1 + q * Math.pow(A, (-lambda * (-k2 + n * Math.log(x2) + 1))))
                        - 1.0 / (1 + q * Math.pow(A, (-lambda * (-k2 + n * Math.log(x2) - 1)))));
                if (M > max)
                    max = M;
            }
        }
        return max / (FunctionL(n, A, q, lambda, x1) * FunctionL(n, A, q, lambda, x2));
    }

    public static double FunctionL(int n, double A, double q, double lambda, double x) {
        double max = 0;
        double M = 0;
        for (int k = -n; k <= (n - 1); k++) {
            M = 0.5 * (1.0 / (1 + q * Math.pow(A, (-lambda * (-k + n * Math.log(x) + 1))))
                    - 1.0 / (1 + q * Math.pow(A, (-lambda * (-k + n * Math.log(x) - 1)))));
            if (M > max)
                max = M;
        }
        return max;
    }

    public static double f(double b, int k1, int k2, int n, double x) {
        return Math.pow(((double) (k2 + 1)) / n - x, b - 1) * Math.exp(((double) (k1)) / n) * Math.exp(x);
    }

    public static double simpsonRule(double a, double b, int n, double b1, int k1, int k2, int n1) {
        if (n % 2 != 0) {
            n++;
        }
        double h = (b - a) / (n - 1);
        double sum = f(b1, k1, k2, n1, a) + f(b1, k1, k2, n1, b);
        for (int i = 1; i < n; i += 2) {
            sum += 4 * f(b1, k1, k2, n1, a + i * h);
        }
        for (int i = 2; i < n - 1; i += 2) {
            sum += 2 * f(b1, k1, k2, n1, a + i * h);
        }

        return sum * h / 3;
    }
    
    
    //Kejt qka kem bo ne ket klase eshte sikur ajo ma heret qe e ka dergu profa
    //veqse tash pjesen e for loopes qe ka qene ne main e kem mar edhe e kem vendose me ni kalse
    //qe  eka emrin ClassTask edhe qe bon extend RecursiveAction, per me mujt me ekzekutu qat 
    //detyre ne menyre paralele
  
 // Kjo osht klasa qe punon si ndares i tasqeve  qaq e forte osht me `RecursiveAction`, s’e nal kush.
    static class ClassTask extends RecursiveAction {
        int startRow, endRow, h, n;
        double[][] result;
        double A, b, q, lambda, d;
        static final int THRESHOLD = 5; // ni threshold Nese ska shume pune, ska nevoje me u nda

        // Konstruktori
        ClassTask(int startRow, int endRow, int h, int n, double[][] result,
                  double A, double b, double q, double lambda, double d) {
            this.startRow = startRow;
            this.endRow = endRow;
            this.h = h;
            this.n = n;
            this.result = result;
            this.A = A;
            this.b = b;
            this.q = q;
            this.lambda = lambda;
            this.d = d;
        }

        @Override
        protected void compute() {
     
            if (endRow - startRow <= THRESHOLD) {
                for (int i = startRow; i < endRow; i++) {
                    for (int j = 0; j < h; j++) {
                        result[i][j] = Function(n, A, b, q, lambda,
                                Math.exp(-1) + i * d,
                                Math.exp(-1) + j * d); // Qitu po e llogarit funksionin
                    }
                }
            } else {
                // e ndajme ne dy pjese right edhe left 
                int mid = (startRow + endRow) / 2;
                ClassTask left = new ClassTask(startRow, mid, h, n, result, A, b, q, lambda, d);
                ClassTask right = new ClassTask(mid, endRow, h, n, result, A, b, q, lambda, d);
                invokeAll(left, right); //ekzekuton dy pune paralele edhe pritum deri sa te perfundojne
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        double A = Math.exp(1), lambda = 4, b = 5, q = 0.9;
        int n = 5;           // 10, 20, 40, 50
        int h = 25;           // dimensioni horizontal
        int startRow = 0;
        int endRow = 25;      // sa rreshta dush me llogarit
     
        double[][] result = new double[h][h];
        double d = (Math.exp(1) - Math.exp(-1)) / (h - 1);
        
        // ktu ne main tash e kemi kriju nji pool
        ForkJoinPool pool = new ForkJoinPool();

        long start = System.currentTimeMillis();
        //e kemi thirr klasen qe e kem bo e kem rujt me ni variabel task
        ClassTask task = new ClassTask(startRow, endRow, h, n, result, A, b, q, lambda, d);
        // edhe qat task ja pasojme pool.invoke()
        pool.invoke(task);  

       
        //prove
       // pool.awaitTermination(10, TimeUnit.SECONDS);  

        long finish = System.currentTimeMillis();
        long timeElapsed = finish - start;
        
        //printojm kohen per ekzekutimin ne milisekonda
        System.out.println("Koha per n = " + n + ": " + timeElapsed + " milisekonda");

       //nese don me printu rezultatin
       // System.out.println("Result[0][0] = " + Result[0][0]);  

       // prove 
//        for (int i = 0; i < h; i++) {
//            for (int j = 0; j < h; j++) {
//                System.out.printf("%.4f  ", Result[i][j]);
//            }
//            System.out.println();
//        }
    }
}