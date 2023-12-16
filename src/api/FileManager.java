package api;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    public static <T> void saveToFile(T object, String filename) {
        try {
            //Saving object in file
            FileOutputStream file = new FileOutputStream(filename);
            ObjectOutputStream out = new ObjectOutputStream(file);

            // serialization of object
            out.writeObject(object);
            out.close();
            file.close();
        } catch(IOException ex) {
            System.out.println("IOException is caught");
        }
    }

    public static <T> ArrayList<T> readFromFile(String filename) {
        ArrayList<T> fileContentList = new ArrayList<>(); // all file objects
        T object; //generic type

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            while (true) {
                try {
                    object = (T) in.readObject();
                    fileContentList.add(object);
                } catch (EOFException e) {
                    break; // End of file
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return fileContentList;
    }
}
