package panCard_Mock;

class PanCard1 {
	
	public static String isValid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}[A=Z]")) {
			return "is Valid pan";
		}
		else {
			return "is not valid pan";
		}
	}
	
}

public class MockitoTest {

	public static void main(String[] args) {
		
		System.out.println(PanCard1.isValid("ABCDE1234A"));

	}

}
