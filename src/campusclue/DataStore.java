package campusclue;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class DataStore {
    private final Path file=Paths.get("data/campus-clue.dat");
    @SuppressWarnings("unchecked")
    public List<Item> load() {
        if(!Files.exists(file))return new ArrayList<>();
        try(ObjectInputStream in=new ObjectInputStream(Files.newInputStream(file))) {
            return (List<Item>)in.readObject();
        } catch(Exception e) {
            System.err.println("Could not load records: "+e.getMessage());
            return new ArrayList<>();
        }
    }
    public void save(List<Item> items) throws IOException {
        Files.createDirectories(file.toAbsolutePath().getParent());
        try(ObjectOutputStream out=new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(new ArrayList<>(items));
        }
    }
}