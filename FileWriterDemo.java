import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {
	public static void main(String[] args) {
		try {
			FileWriter fw = new FileWriter("filename.txt");
			fw.write("Hello World");
			fw.close();

			System.out.println("Successfully wrote to the file.");
		} catch(IOException e) {
			System.out.println("An error occured: " + e);
		}
	}
}