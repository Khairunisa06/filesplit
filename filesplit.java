import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class filesplit{

    public static void createInputFile() throws IOException {
        String content = """
        Ini adalah file input otomatis yang dibuat oleh program.
        Program ini akan membagi isi file menjadi beberapa potongan.
        Setiap potongan akan dimasukkan ke dalam Queue untuk diproses.
        Silakan gunakan program ini untuk melihat cara kerja pemotongan file.
        """;

        FileWriter writer = new FileWriter("input.txt");
        writer.write(content);
        writer.close();

        System.out.println("File input.txt berhasil dibuat secara otomatis!\n");
    }

    public static void main(String[] args) {

        try {

            createInputFile();

            String content = new String(Files.readAllBytes(Paths.get("input.txt")));

            Scanner input = new Scanner(System.in);
            System.out.print("Masukkan jumlah potongan file: ");
            int parts = input.nextInt();

            Queue<String> queue = new LinkedList<>();

            int length = content.length() / parts;
            int start = 0;

            for (int i = 0; i < parts; i++) {
                int end = (i == parts - 1) ? content.length() : start + length;
                String chunk = content.substring(start, end);

                queue.add(chunk);
                start = end;
            }

            System.out.println("\n=== HASIL PEMOTONGAN FILE ===");
            int index = 1;

            while (!queue.isEmpty()) {
                System.out.println("\nBagian " + index + ":");
                System.out.println(queue.poll());
                index++;
            }

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membuat atau membaca file.");
        }
    }
}
