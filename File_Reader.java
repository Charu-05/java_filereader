package File_handle;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class File_Reader {
   public static void main(String[] args)throws Exception{
    try {
        FileReader fr=new FileReader("Sidddarth.txt");
        BufferedReader br=new BufferedReader(fr);
        String line=br.readLine();
        while(line!=null){
            System.out.println(line);
            line=br.readLine();
        }
        br.close();
    } catch (FileNotFoundException e) {
        System.out.println("Throws error");
    }
   } 
}
