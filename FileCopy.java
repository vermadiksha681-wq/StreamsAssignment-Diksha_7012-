/* 1. File Handling - Read and Write a Text File
📌 Problem Statement:
Write a Java program that reads the contents of a text file and writes it into a new file. If the source file does not exist, display an appropriate message.
Requirements:
Use FileInputStream and FileOutputStream.
Handle IOException properly.
Ensure that the destination file is created if it does not exist.
 */

import java.io.*;
public class FileCopy {
    public static void main(String[] args) {
        String source = "source.txt";
        String destination = "output.txt";
        FileInputStream fis = null;
        FileOutputStream fos = null;
        try {
            File srcFile = new File(source);
            if (!srcFile.exists()) {
                System.out.println("Source file does not exist: " + source);
                return;
            }

            fis = new FileInputStream(source);
            fos = new FileOutputStream(destination);   

            int data;
            System.out.println("Copying content...");
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
            System.out.println("File copied successfully to: " + destination);
        } catch (IOException e) {
            System.out.println("Error during file operation: " + e.getMessage());
        } finally {
            try {
                if (fis != null) fis.close();
                if (fos != null) fos.close();
            } catch (IOException e) {
                System.out.println("Error closing the streams.");
            }
        }
    }
}
