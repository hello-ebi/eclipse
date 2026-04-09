import java.nio.file.Files;
import java.nio.file.Paths;

public class eclipse {
    public static void main(String[] args) throws Exception {

        String text = new String(Files.readAllBytes(Paths.get("eclipseAscii.txt")));

        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i));
            Thread.sleep(1);
        }

    }
}