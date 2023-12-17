package api;
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    public static <T> void saveToFile(T object, String filename) {
        ArrayList<T> fileContent= FileManager.readFromFile(filename);
        fileContent.add(object);

        try {
            FileOutputStream file = new FileOutputStream(filename);
            ObjectOutputStream out = new ObjectOutputStream(file);

            // serialization of object
            out.writeObject(fileContent);
            out.close();
            file.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public static <T> ArrayList<T> readFromFile(String filename) {
        ArrayList<T> fileContentList = new ArrayList<>();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            // Reading the ArrayList from the file
            fileContentList = (ArrayList<T>) in.readObject();
        } catch (EOFException e) {
            // End of file
        } catch (IOException | ClassNotFoundException e) {
            return fileContentList; // returning empty ArrayList
            //e.printStackTrace();
        }
        return fileContentList; // all file objects
    }
}
