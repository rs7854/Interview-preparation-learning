package JavaTopics.Other;

import java.io.*;


public class TryWithResourcesDemo{


    void readFile(){
        String filePath = "output.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    void writeFile(){
        String outputFile = "output.txt";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            bw.write("Hello, try-with-resources!");
            bw.newLine();
            bw.write("This automatically closes the file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args)  {

       TryWithResourcesDemo d = new TryWithResourcesDemo();
       d.readFile();

    }



}
