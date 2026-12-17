package exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MultipleExceptionHandling {
    static void main(String[] args) {
        File file = new File("files/numbers.txt");

        try {
            Scanner fileReader = new Scanner(file);
            while(fileReader.hasNext()) {
                System.out.println(fileReader.nextDouble());
            }
        }
        catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch(InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}
