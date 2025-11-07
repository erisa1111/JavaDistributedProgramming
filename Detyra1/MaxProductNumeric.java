package Detyra1;

public class MaxProductNumeric {

	public static double Function(int n, double A, double b, double q, double lambda, double x1, double x2) {
		double max = 0;
		double M = 0;
		for (int k1 = -n; k1 <= (n - 1); k1++) {
			for (int k2 = -n; k2 <= (n - 1); k2++) {
				M = b * Math.pow(n, b) * simpsonRule((double) k2 / n, (double) (k2 + 1) / n, 10000, b, k1, k2, n) * 1.0
						/ 2.0
						* (1.0 / (1 + q * Math.pow(A, (-lambda * (-k1 + n * Math.log(x1) + 1))))
								- 1.0 / (1 + q * Math.pow(A, (-lambda * (-k1 + n * Math.log(x1) - 1)))))
						* 1.0 / 2.0 * (1.0 / (1 + q * Math.pow(A, (-lambda * (-k2 + n * Math.log(x2) + 1))))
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
			M = 1.0 / 2.0 * (1.0 / (1 + q * Math.pow(A, (-lambda * (-k + n * Math.log(x) + 1))))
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

	public static void main(String arg[]) {
		double A = Math.exp(1), lambda = 4, b = 5, q = 0.9;
		int n = 40, h = 25;
		double[][] Result = new double[h][h];
		double d = (Math.exp(1) - Math.exp(-1)) / (h - 1);

		long start = System.currentTimeMillis();

		for (int i = 0; i < h; i++)
			for (int j = 0; j < h; j++)
				Result[i][j] = Function(n, A, b, q, lambda, Math.exp(-1) + i * d, Math.exp(-1) + j * d);

		long finish = System.currentTimeMillis();
		long timeElapsed = finish - start;
		System.out.println("Koha " + (timeElapsed) + " milisekonda");
		for (int i = 0; i < h; i++) {
			for (int j = 0; j < h; j++)
				System.out.printf("  " + Result[i][j]);
			System.out.println(";");
		}
	}
}
