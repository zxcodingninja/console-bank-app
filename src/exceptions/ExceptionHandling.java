package exceptions;

import java.io.File;
import java.io.IOException;

public class ExceptionHandling {
    static void main(String[] args) {
        File file = new File("resources/nonexistent.txt");
        try {
            file.createNewFile();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
