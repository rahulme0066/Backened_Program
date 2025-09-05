package practice_serialize;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable{
	String name;
	int level;
	long score;
	int life;
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}


public class Run1_Ser {

	public static void main(String[] args) throws Throwable  {
		NFSGame user1Obj=new NFSGame("Rahul", 10, 50000, 2);
		FileOutputStream fileOut=new FileOutputStream("./file.txt");
		ObjectOutputStream objOut=new ObjectOutputStream(fileOut);
		objOut.writeObject(user1Obj);
		System.out.println("========End=========");

	}

}
