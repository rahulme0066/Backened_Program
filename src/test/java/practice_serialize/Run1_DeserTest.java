package practice_serialize;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Run1_DeserTest {

	public static void main(String[] args) throws Throwable {
		
		FileInputStream input=new FileInputStream("./file.txt");
		
		ObjectInputStream objIn=new ObjectInputStream(input);
		
		NFSGame user1Obj=(NFSGame)objIn.readObject();
		System.out.println(user1Obj.name);
		System.out.println(user1Obj.level);
		System.out.println(user1Obj.score);
		System.out.println(user1Obj.life);




	}

}
