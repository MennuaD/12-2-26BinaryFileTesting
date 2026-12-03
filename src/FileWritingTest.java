import java.io.*;
import java.util.Arrays;

public class FileWritingTest {
    public static void main(String[] args){
        try {
            FileOutputStream fstream = new FileOutputStream("Info.dat", true);
            DataOutputStream outputStream = new DataOutputStream(fstream);
            FileInputStream fiStream = new FileInputStream("Info.dat");
            outputStream.writeUTF("Hello.");
            outputStream.writeUTF("How are you!");
            System.out.print(Arrays.toString(fiStream.readAllBytes()));
            fstream.close();
            outputStream.close();
            fiStream.close();
            /*
            fstream = new FileOutputStream("Info.dat");
            outputStream = new DataOutputStream(fstream);
            fiStream = new FileInputStream("Info.dat");
            outputStream.writeUTF("I am well!");
            System.out.print("\n");
            System.out.print(Arrays.toString(fiStream.readAllBytes()));
            fiStream.close();
             */
        }catch (Exception e){
            System.out.println("File not found");
        }
    }
}
