package lec2;

public class lotter2_game {

	public static void main(String[] agrs) {
		int n = 450;
		if (n <= 100 && n <= 350) {
			System.out.println("Bike");
			if (n <= 189) {
				System.out.println("ktm");
			} else {
				System.out.println("hero");

			}
		} else if (n <= 450 && n <= 585) {
			System.out.println("Mac");
			if (n <= 450) {
				System.out.println("m1");
			} else {
				System.out.println("m4");
			}

		} else if (n <= 51 && n <= 99) {
			System.out.println("Cycle");
			if (n <= 51) {
				System.out.println("ATLES");
			} else {
				System.out.println("AVON");

			}
		}

		else if (n <= 642 && n <= 755) {
			System.out.println("Car");
			if (n <= 642) {
				System.out.println("thAR");
			} else {
				System.out.println("xyz");
			}
		}

		else {
			System.out.println("Happy birthday to you");
		}
	}

}
