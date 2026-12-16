package exams.threads.coords;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CoordsRead {

    //Sem pridate vsechny :)
    static List<Coordinates> all;
    //tady jsou ty souradnice, ktere jsou vpravo nahore, (maji kladne X i Y)
    static List<Coordinates> first;
    //Zbyle si pripravte...
    
    
    static void processOneFile(String fileName) throws IOException {
        
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        //single thread pristup
        String basename = "data/coords";
        int amount = 50;
        //vse singlethread (muzete pouzit pro kontrolu):
//        for (int i = 0; i < amount; i++) {
//            processOneFile(basename + i + ".txt");
//        }

      
        System.out.println(all.size());
    }
}

class Coordinates {
    int x, y;
    //soubor, ve kterem se souradnice nachazi
    String originFile;
    //radka v onom souboru
    int lineNum;

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    
    }

public Coordinates(int x, int y, String fileName, int lineNum) {
        this.x = x;
        this.y = y;
        this.originFile = originFile;
        this.lineNum = lineNum;
    }

    @Override
    public String toString() {
        return "[" + x + "," + y + "]";
    }
}
