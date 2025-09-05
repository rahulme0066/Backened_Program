package encryption;

import org.testng.annotations.Test;

public class AESEnpTest {
	
	@Test
	public void SampleTest() throws Exception {
		
		String privateKey="AcO3tEam@j!t4_#1";
		String data="deepak";
		
		EncrypAndDecryptUtility ed=new EncrypAndDecryptUtility();
		
		System.out.println(ed.encrypt(data, privateKey));
		
		System.out.println(ed.decrypt("M2zfN7AvgqPCe79oV0pRtQ==", privateKey));
		
		
		
		
		
	}
	
	
	

}
