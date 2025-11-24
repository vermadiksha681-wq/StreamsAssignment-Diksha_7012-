/* 5. ByteArray Stream - Convert Image to ByteArray
📌 Problem Statement:
Write a Java program that converts an image file into a byte array and then writes it back to another image file.
Requirements:
Use ByteArrayInputStream and ByteArrayOutputStream.
Verify that the new file is identical to the original image.
Handle IOException. */

import java.io.*;
public class ImageByteArrayExample {
    public static void main(String[] args) {
        String inputImage = "input.jpg";     
        String outputImage = "output.jpg";    
        try {
            FileInputStream fis = new FileInputStream(inputImage);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            int data;
            while ((data = fis.read()) != -1) {
                baos.write(data); 
            }
            fis.close();
            byte[] imageBytes = baos.toByteArray();
            System.out.println("Image successfully converted to byte array!");
            ByteArrayInputStream bais = new ByteArrayInputStream(imageBytes);
            FileOutputStream fos = new FileOutputStream(outputImage);
            int b;
            while ((b = bais.read()) != -1) {
                fos.write(b);
            }

            fos.close();
            bais.close();
            System.out.println("New image created successfully: " + outputImage);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

