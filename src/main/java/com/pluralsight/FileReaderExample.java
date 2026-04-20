package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class FileReader {
    public static void main(String[] args) throws FileNotFoundException{
        FileReader fileReader = new FileReader ();
        BufferedReader bufferedReader = new BufferedReader (fileReader);
        while (bufferedReader.readLine ()){

        }
    }
}
