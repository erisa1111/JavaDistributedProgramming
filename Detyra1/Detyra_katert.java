package Detyra1;
import java.util.concurrent.ConcurrentHashMap;


public class Detyra_katert {
	// Krijojm nje HashMap e sigurt per multi-threading
		private static ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap();

		public static void main(String[] args) {
			// Shtojm disa vlera n’fillim, veç per me pas diçka n’to
			for (int i = 0; i < 3; i++) {
				map.put("Key" + i, i);
			}

			// Ky thread osht shkruesi – po shton elemente t’reja ne Map
			Thread writer = new Thread(new Runnable() {
				@Override
				public void run() {
					for (int i = 4; i < 10; i++) {
						String mapElement = "Key" + i;
						System.out.println("Tu shtu element n'map: " + mapElement);
						map.put(mapElement, i); // Shto vleren

						try {
							Thread.sleep(1000); // Pusho 1 sekonnd
						} catch (InterruptedException e) {
							e.printStackTrace(); // Nese ndodh naj problem
						}
					}
				}
			});

			// Ky eshte lexuesi – po lexon map-in qysh osht n’at moment
			Thread reader = new Thread(new Runnable() {
				@Override
				public void run() {
					for (int i = 0; i < 10; i++) {
						System.out.println("Tu lexu prej map: " + map); // Lexon krejt hashmap-in
						try {
							Thread.sleep(1000); // Pushon pak ndermjet leximeve 
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}
			});

			// I startojm dy threadat – nisen me punu paralel
			writer.start();
			reader.start();

			// Presim deri sa te perfundojn krejt punet (threads)
			try {
				writer.join();
				reader.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			// Printo map-in final, kur krejt ka mbaru
			System.out.println("Map-i final osht: " + map);
		}
	}