
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class App {

    public static void main(String[] args) throws Exception {

        String[] stringArajs = {"viens", "divi", "trīs", "četri", "pieci"};

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("out.txt"))) {
            writer.write("Pirmā rindiņa\n");
            writer.write("Otrā rindiņa");

            for (String vards : stringArajs) {
                writer.write(vards + "\n");
            }

        } catch (Exception _) {
            System.out.println("Kļūda ierakstot failā!");    
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("out.txt"))) {

            String rinda;
            while ((rinda = reader.readLine()) != null) {
                System.out.println(rinda);
            }

        } catch (Exception _) {
            System.out.println("Kļūda nolasot failu!");
        }

    }
}
