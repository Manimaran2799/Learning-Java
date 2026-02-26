
public class SearchingElements_LinearSearch {

	public static void main(String[] args) {

		String a[] = { "Leo", "Dilli", "Vikram", "JD", "Deva" };

		String Expected = "Leo";

		boolean bool = false;

		for (String x : a) {

			if (x == Expected) {
				System.out.println("Match found");
				bool = true;
				break;
			}

		}

		if (bool == false) {
			System.out.println("Match not found");
		}

	}

}
