import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ShortLister {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();

            try {
                Scanner scanner = new Scanner(file);
                Filter filter = new ShortWordFilter();

                while (scanner.hasNext()) {
                    String word = scanner.next().replaceAll("[^a-zA-Z]", "");

                    if (filter.accept(word)) {
                        System.out.println(word);
                    }
                }

                scanner.close();

            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
            }
        }
    }
}
