package panCard_Mock;

import org.mockito.Mockito;

class PanCard {
	
	public static String isValid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}[A=Z]")) {
			return "is Valid pan";
		}
		else {
			return "is not valid pan";
		}
	}
	
public static  PanCard getMockObject() {
	PanCard mocObj = Mockito.mock(PanCard.class);
	Mockito.when(mocObj.isValid("ABCDE1234A")).thenReturn("Valid Pan Card");
	Mockito.when(mocObj.isValid("ABCDE1234B")).thenReturn("Valid Pan Card");
	Mockito.when(mocObj.isValid("ABCDE1234C")).thenReturn(" not Valid Pan Card");
	
	return mocObj;
}

}

public class MockitoTest2 {

	public static void main(String[] args) {
		
	//	System.out.println(PanCard.isValid("ABCDE1234A"));
		       PanCard obj = PanCard.getMockObject();
		       System.out.println(obj.isValid("ABCDE1234A"));

	}

}
