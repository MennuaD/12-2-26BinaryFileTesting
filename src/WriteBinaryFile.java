import java.io.*;

public class WriteBinaryFile {
    public static void main(String[] args) throws IOException{
        int[] numbers = {20, 30, 40, 50, 60, 70, 80}; //creates int array
        FileOutputStream fstream = new FileOutputStream("Numbers.dat"); //opens binary file for input
        DataOutputStream outputFile = new DataOutputStream(fstream);
        System.out.println("Writing to the file...");
        //Mennua Netri Herta Davis
        for(int i = 0; i <= numbers.length - 1; i++){ //writes array elements to file
            outputFile.writeInt(numbers[i]);
        }
        outputFile.close(); //closes file
        System.out.println("Done.");
    }
}
