package threads;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class GenData {


    public static void main(String[] args) {
        String folder = "data/darky";
        String name = "seznam";
        int amount = 64;
        int lines = 100_000;

        List<String> names = List.of(
                "Kuba", "Matěj", "Tobias", "Alois",
                "Kuba 2.0", "Martin", "Tim", "Honza",
                "Petr", "Filip", "Adam", "David",
                "Vojta", "Tomáš", "Ondra", "Lukáš"
        );

        List<String> presents = List.of(
                "Filament",
                "DDR3 RAM 2GB",
                "1,5L Kofola",
                "Sada šroubováků",
                "USB flash disk 256MB",
                "Arduino Uno",
                "Raspberry Pi",
                "Teplovodivá pasta",
                "RGB LED pásek",
                "Ethernetový kabel 20m",
                "Použitý Intel Celeron",
                "Herní podložka pod myš",
                "Pytlík stahovacích pásek",
                "Deodorant",
                "Žiletka",
                "Licence na WinRAR",
                "Neaktivovaný Windows 11",
                "Krabice od RTX 5090",
                "Mechanická klávesnice",
                "Balení čínských nudlí",
                "Energetický nápoj",
                "Gumová kachnička na debugging",
                "DVD s Windows Vista",
                "VGA kabel",
                "Ponožky s tučňákem",
                "Předplatné GitHub Copilot"
        );
        generateData(folder, name, amount, lines, names, presents);
    }

    private static void generateData(String folder, String name, int amount, int lines, List<String> names, List<String> presents) {
        try{
            Files.createDirectories(Paths.get(folder));
        } catch (IOException e) {
            System.err.println("Could not create folder with name: " + folder);
            System.err.println(e.getMessage());
        }

        String baseName = Paths.get(folder, name).toString();
        Random random = new Random();

        for (int i = 0; i < amount; i++) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(baseName + i + ".txt"))) {

                for (int j = 0; j < lines; j++) {
                    String person = names.get(random.nextInt(names.size()));
                    String present = presents.get(random.nextInt(presents.size()));

                    int quantity = random.nextInt(5) + 1;
                    boolean defective = random.nextDouble() < 0.02;

                    pw.println(person + ";" + present + ";" + quantity + ";" + defective);
                }

            } catch (IOException e) {
                System.err.println("Could not create file :-C");
                System.err.println(e.getMessage());
            }
        }
    }
}
