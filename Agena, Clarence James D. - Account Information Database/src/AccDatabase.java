//Clarence James D. Agena - BSIT 2105

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;


import InfoData.Profiler;

public class AccDatabase {
    public AccDatabase(){
        try{
            file = new File("account.data");
            if(!file.exists()){
                file.createNewFile();
            }
        }catch(Exception e){}
    }

    public ArrayList<Profiler> readFile(){
        ArrayList<Profiler> array = new ArrayList<>();
        try{
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()){
                String raw = sc.nextLine();
                String[] substrings = raw.trim().split("/");
                Profiler s = new Profiler(Integer.parseInt(substrings[0]), substrings[1], substrings[2], Double.parseDouble(substrings[3]));
                array.add(s);
            }
            sc.close();
        }catch(Exception e){}
        return array;
    }

    public void UpdateFile(ArrayList<Profiler> profiler){
        try{
            FileWriter writer = new FileWriter(file);
            for (Profiler s : profiler) {
                writer.write(s.seralized());
            }
            writer.close();
        }catch(Exception e){}
    }

    File file;
}
