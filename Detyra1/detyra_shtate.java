package Detyra1;

import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;

public class detyra_shtate {
	    // klasa CountOddNumbers trashegon prej RecursiveTask<Integer>
		public static class CountOddNumbers extends RecursiveTask<Integer> {
			// nese pjesa o ma e vogel se kaq, bohet direkt pa ndarje
			static final int threshold = 100_000;
			int[] array;
			int start;
			int end;

			// konstruktori merr array dhe kufijt start dhe end
			public CountOddNumbers(int[] array, int start, int end) {
				this.array = array;
				this.start = start;
				this.end = end;
			}

			@Override
			protected Integer compute() {
				// nese pjesa o e vogel sa threshold, i numerojm direkt
				if (end - start <= threshold) {
					int count = 0;
					for (int i = start; i < end; i++) {
						if (array[i] % 2 != 0) {
							count++; // numrojm sa numra jon tek
						}
					}
					return count;
				} else {
					// perndryshe e ndajm pjesen per mes
					int mesi = (start + end) / 2;

					// krijojm dy detyra/tasks
					CountOddNumbers leftTask = new CountOddNumbers(array, start, mesi);
					CountOddNumbers rightTask = new CountOddNumbers(array, mesi, end);

					// e qojm leftTask n’tjeter thread
					leftTask.fork();
					// e llogarisim pjesen e djatht ne ket thread
					int R_result = rightTask.compute();
					// e marrim rezultatin prej pjeses majt
					int L_result = leftTask.join();

					// kthejm shumën e dy pjesve
					return L_result + R_result;
				}
			}
		}

		public static void main(String[] args) {
			// madhësia e array 
			int size = 10_000_000;
			int[] numbers = new int[size];

			// e mbushim arrayn me numra random deri n'1000
			Random random = new Random();
			for (int i = 0; i < size; i++) {
				numbers[i] = random.nextInt(1_000);
			}

			// krijojm ForkJoinPool
			ForkJoinPool pool = new ForkJoinPool();
			// krijojm detyren
			CountOddNumbers task = new CountOddNumbers(numbers, 0, numbers.length);

			// e masim kohen
			long startTime = System.currentTimeMillis();
			int oddCount = pool.invoke(task);
			long endTime = System.currentTimeMillis();

			// e printojm rezultatin
			System.out.println("Numri total i numrave tek: " + oddCount);
			System.out.println("Koha e ekzekutimit: " + (endTime - startTime) + "ms");
		}
	}