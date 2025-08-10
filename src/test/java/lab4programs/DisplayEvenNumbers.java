package lab4programs;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DisplayEvenNumbers {
    public static void main(String[] args) {
        String fileName = "numbers.txt";

       
        try (FileWriter fw = new FileWriter(fileName)) {
            for (int i = 0; i <= 10; i++) {
                fw.write(i + (i < 10 ? "," : ""));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

       
        try (Scanner sc = new Scanner(new File(fileName))) {
            sc.useDelimiter(",");
            System.out.println("Even numbers:");
            while (sc.hasNextInt()) {
                int num = sc.nextInt();
                if (num % 2 == 0) {
                    System.out.print(num + " ");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
