import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;


public class ReaderHelper {



    public static List<String> readFile(String path) throws FileReadException {
        FileReader fr = null;
        try {
            fr = new FileReader(path);
        } catch (FileNotFoundException e) {
            throw new FileReadException();
        }
        BufferedReader br = new BufferedReader(fr);
        String line;
        List<String> list = new java.util.ArrayList<>();

        while(true){
            try {
                if ((line = br.readLine()) == null) break;
            } catch (IOException e) {
                throw new FileReadException();
            }
            list.addFirst(line);
        }
        return list;
    }

    public static HashMap<String,String> getDict(List<String> lines) throws InvalidFileFormatException {
        HashMap<String,String> map = new HashMap<>();
        for(String line : lines){
            String[] objs = line.split("\\|");
            if(objs.length == 2){
               map.put(objs[0].toLowerCase().trim(),objs[1].toLowerCase().trim());
            }else{
                throw new InvalidFileFormatException();
            }
        }
        return map;
    }

}
