package api;
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    // serialization of object
    public static <T> void saveToFile(T object, String filename) {
        ArrayList<T> fileContent= FileManager.readFromFile(filename); // previous file content
        fileContent.add(object);

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))){
            out.writeObject(fileContent);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    // deserialization of file
    public static <T> ArrayList<T> readFromFile(String filename) {
        ArrayList<T> fileContentList = new ArrayList<>();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            // Reading the ArrayList from the file
            fileContentList = (ArrayList<T>) in.readObject();
        } catch (FileNotFoundException e) {
            return fileContentList; // returning empty ArrayList
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return fileContentList; // all file objects
    }
}
