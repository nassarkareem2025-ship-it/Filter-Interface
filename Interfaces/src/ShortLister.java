import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static java.nio.file.StandardOpenOption.CREATE;

public class ShortLister {

    public static void main(String[] args) {

        File workingDirectory = new File(System.getProperty("user.dir"));
        JFileChooser fileChooser = new JFileChooser(workingDirectory);
        fileChooser.setCurrentDirectory(workingDirectory);

        int result = fileChooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            System.out.println("Selected file:" + selectedFile.getAbsolutePath());

            ArrayList<String> lines = new ArrayList<>();

            try {
                Path file = selectedFile.toPath();
                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                int line = 0;

                while (reader.ready()) {
                    String word;
                    word = reader.readLine();
                    lines.add(word);
                    line++;
                    System.out.printf("\nLine %4d %-60s", line, word);
                }
                reader.close();

                ShortWordFilter filter = new ShortWordFilter();

                System.out.println("\n Short words (less than 5 letters):");
                for (String word : lines){
                    if (filter.accept(word)){
                        System.out.println(word);
                    }
                }


            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
