package File_handle;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.Buffer;

public class Filewrite_example {
    public static void main(String[] args) {
        try {
            FileWriter fw=new FileWriter("Sidddarth.txt",true);
            BufferedWriter bw=new BufferedWriter(fw);
            bw.newLine();
            bw.append("My name is Siddarth.");
            bw.newLine();
            bw.append("I am from Theni");
            bw.newLine();
            bw.append("I completed degree");
            bw.newLine();
            bw.append("Now I am studying Full Stack Development");
            bw.close();
            
            System.out.println("add successfully!");
        } catch (IOException e) {
         System.out.println("It throw some exception");
        }
        


    }
    
}
