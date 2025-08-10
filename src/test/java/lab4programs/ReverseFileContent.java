package lab4programs;

import java.io.*;

public class ReverseFileContent {
    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                String reversed = new StringBuilder(line).reverse().toString();
                bw.write(reversed);
                bw.newLine();
            }

            System.out.println("Reversed content written to " + outputFile);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
