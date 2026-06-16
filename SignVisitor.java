import java.io.FileWriter;

public class SignVisitor {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("guestbook.txt", true);

            writer.write("Ritesh\n");

            writer.close();

            System.out.println("Visitor added to guestbook.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}