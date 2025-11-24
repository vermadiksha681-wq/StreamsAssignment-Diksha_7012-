/* 6. Filter Streams - Convert Uppercase to Lowercase
📌 Problem Statement:
Create a program that reads a text file and writes its contents into another file, converting all uppercase letters to lowercase.
Requirements:
Use FileReader and FileWriter.
Use BufferedReader and BufferedWriter for efficiency.
Handle character encoding issues. */

import java.io.*;
public class UpperToLower {
    public static void main(String[] args) {
        String source = "input.txt";
        String destination = "output.txt";
        try {
            FileReader fr = new FileReader(source);
            BufferedReader br = new BufferedReader(fr);
            FileWriter fw = new FileWriter(destination);
            BufferedWriter bw = new BufferedWriter(fw);
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line.toLowerCase());
                bw.newLine();
            }
            br.close();
            bw.close();
            System.out.println("File converted successfully! Check: " + destination);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
