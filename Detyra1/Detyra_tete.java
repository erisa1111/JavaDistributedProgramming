package Detyra1;

public class Detyra_tete {
	
	// funksion per shumzim sekuencial te matricave
    public static double[][] ShumzimiSkncl(double[][] a, double[][] b) {
        int x = a.length;       // nr i rreshtave te matrices a
        int y = b[0].length;    // nr i kolonave te matrices b
        int z = b.length;       // nr i rreshtave te b (ose kolonat e a)

        double[][] result = new double[x][y]; // rezultati final

        // i bojm shumzimin e matrices si zakonisht 
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                for (int k = 0; k < z; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    // funksion per shumzim paralel t'matricave
    public static double[][] ShumzimiPrl(double[][] a, double[][] b) {
        int x = a.length;
        int y = b[0].length;
        double[][] result = new double[x][y];

        // sa core i ka CPU-ja, aq threads
        int numThreads = Runtime.getRuntime().availableProcessors();
        Thread[] threads = new Thread[numThreads];
        
        //qitu veq e kom nda dmth punen sa rreshta me ja nda secilit thread
        // e ndajm punen sipas rreshtave
        int rowsPerThread = x / numThreads;

        for (int i = 0; i < numThreads; i++) {
            int startRow = i * rowsPerThread;
            int endRow;

            // threadi i fundit merr cka ka met
            if (i == numThreads - 1) {
                endRow = x;
            } else {
                endRow = startRow + rowsPerThread;
            }

            // krijojm thread per me shumzu
            threads[i] = new Thread(new Multiply(a, b, result, startRow, endRow));
            threads[i].start();
        }

        // presim krejt threadat me perfundu
        try {
            for (Thread t : threads) {
                t.join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return result;
    }

    // klasa qe punon me shumzimin e nji pjese t'matrices
    static class Multiply implements Runnable {
        private double[][] a, b, result;
        private int startRow, endRow;

        public Multiply(double[][] a, double[][] b, double[][] result, int startRow, int endRow) {
            this.a = a;
            this.b = b;
            this.result = result;
            this.startRow = startRow;
            this.endRow = endRow;
        }

        @Override
        public void run() {
            int cols = b[0].length;
            int innerDim = b.length;

            // e llogarit veq pjesen e vet t'rreshtave
            for (int i = startRow; i < endRow; i++) {
                for (int j = 0; j < cols; j++) {
                    for (int k = 0; k < innerDim; k++) {
                        result[i][j] += a[i][k] * b[k][j];
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        int size = 500; // madhesia e matricave
        double[][] a = new double[size][size];
        double[][] b = new double[size][size];

        // i mbushim me vlera random
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                a[i][j] = Math.random();
                b[i][j] = Math.random();
            }
        }

        // e masim kohen per shumzimin sekuencial
        long startTime = System.currentTimeMillis();
        double[][] seqResult = ShumzimiSkncl(a, b);
        long endTime = System.currentTimeMillis();
        System.out.println("Koha per shumzim sekuencial: " + (endTime - startTime) + " ms");

        // e masim kohen per shumzimin paralel
        startTime = System.currentTimeMillis();
        double[][] parResult = ShumzimiPrl(a, b);
        endTime = System.currentTimeMillis();
        System.out.println("Koha per shumzim paralel: " + (endTime - startTime) + " ms");
    }
}