import java.io.*;

public class ReadBinaryFile {
    public static void main(String[] args) throws IOException{
        int number; //holds a number for printing
        boolean endOfFile = false; //end of file flag

        FileInputStream fistream = new FileInputStream("Numbers.dat"); //opens Numbers.dat
        DataInputStream inputFile = new DataInputStream(fistream);
        System.out.println("Reading numbers from the file: ");
        //Mennua Netri Herta Davis
        while (!endOfFile){ //reads from the file and prints contents
            try {
                number = inputFile.readInt();
                System.out.print(number + " ");
            }catch (EOFException e){
                endOfFile = true;
            }
        }
        inputFile.close(); //closes file
        System.out.println("\nDone.");
    }
}
