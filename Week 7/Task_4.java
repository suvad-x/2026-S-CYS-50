import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class Task4
{
    public static void main(String[] args) throws IOException
    {
//        try (FileWriter myFile = new FileWriter("abc.txt")) {
//            myFile.write("suvad");
//            System.out.println("Successfully wrote to the file.");
//        }

        File fileToDelete = new File("abc.txt");
        if (fileToDelete.delete())
        {
            System.out.println("File deleted successfully.");
        } else
        {
            System.out.println("Failed to delete the file.");
        }
    }
}

