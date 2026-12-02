package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class OrderFileStore {

    private static final String FILE_NAME = "orders.txt";

    public static void ghiFile(List<Order> orders) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(
                Paths.get(FILE_NAME), StandardCharsets.UTF_8)) {

            for (Order o : orders) {
                for (CartItem item : o.getItems()) {
                    bw.write(o.getId() + "|"
                            + o.getCustomer().getId() + "|"
                            + item.getProduct().getId() + "|"
                            + item.getQuantity());
                    bw.newLine();
                }
            }
        }

        System.out.println("Luu danh sach don hang thanh cong.");
    }

    public static void docFile() throws IOException {
        try (BufferedReader br = Files.newBufferedReader(
                Paths.get(FILE_NAME), StandardCharsets.UTF_8)) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            if (!Files.exists(Paths.get(FILE_NAME))) {
                throw new IOException("Khong tim thay file orders.txt!");
            }
            throw e;
        }
    }
}