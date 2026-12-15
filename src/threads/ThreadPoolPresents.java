package threads;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ThreadPoolPresents {
    public static List<Present> presentList = new ArrayList<>();

    public static void loadOneFile(String path){
        try ( BufferedReader br = new BufferedReader(new FileReader(Path.of(path).toFile()))){
            String line;
            while((line = br.readLine()) != null){
                String[] tokens = line.trim().split(";");

                presentList.add(new Present(
                    tokens[0],
                    tokens[1],
                    Integer.parseInt(tokens[2]),
                    Boolean.parseBoolean(tokens[3])
                ));
            }

        } catch (FileNotFoundException e) {
            System.err.println("File not found, provide correct path. (Provided: " + path + ")");
        } catch (IOException e) {
            System.err.println("Something went wrong");
            System.err.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        String path = "data/darky/";
        String fileName = "seznam";

        // pocet souboru A SLOZEK ve slozce "path"
        int fileCount = new File(path).listFiles().length;

        for (int i = 0; i < fileCount; i++) {
            loadOneFile(path + fileName + i + ".txt");
        }

        System.out.println(presentList.size());
    }
}

class Present{
    String recepient;
    String itemName;
    int qty;
    boolean isDefective;

    public Present(String recepient, String itemName, int qty, boolean isDefective) {
        this.recepient = recepient;
        this.itemName = itemName;
        this.qty = qty;
        this.isDefective = isDefective;
    }

    @Override
    public String toString() {
        return "Present{" +
                "recepient='" + recepient + '\'' +
                ", itemName='" + itemName + '\'' +
                ", qty=" + qty +
                ", isDefective=" + isDefective +
                '}';
    }
}