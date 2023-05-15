package tp09;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Writer;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.util.Collections;

public class DicoJava{
public static void main(String[] args){
        ArrayList<String> list = new ArrayList<String>();
        String[] mots;
        try(BufferedReader buff = new BufferedReader(new FileReader("DicoJava.txt"));){
            String line = buff.readLine();
            while(line != null){
                //list.add(line);
                mots=line.split("\t");
                list.add(mots[0]);
                line=buff.readLine();
            }
            Collections.sort(list);
        }catch(FileNotFoundException fnfe){
            System.out.println("Error : File not found.");
        }catch(IOException ioe){
            System.out.println("Error : IOException when reading.");
        };
        try(Writer fw = new FileWriter("MotsJava.txt");){
            for(String s: list){
                fw.write(s);
                fw.write("\n");
            }
        }catch(IOException ioew){
            System.out.println("Error : IOException when writing.");
        }
    }
}