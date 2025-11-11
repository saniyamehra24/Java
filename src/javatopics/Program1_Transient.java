package javatopics;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class User implements Serializable{
	int id;
	String name;
	transient String pass;
	User(int id,String name,String pass)
	{
		this.id=id;
		this.name=name;
		this.pass=pass;
		}
}

public class Program1_Transient {
	public static void main(String[] args) throws Exception {
		File file=new File("C:\\Users\\Saniya.Mehra\\Downloads\\test1.txt");
		
		User obj =new User(101,"Rajat","Pass@123");
		FileOutputStream fos=new FileOutputStream(file);
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(obj);
		
		FileInputStream fis=new FileInputStream(file);
		ObjectInputStream ios=new ObjectInputStream(fis);
		User obj2=(User)ios.readObject();
		System.out.println(obj2.id+" "+obj2.name+" "+obj2.pass);
	}
}
