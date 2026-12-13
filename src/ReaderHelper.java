import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;


public class ReaderHelper {



    public static List<String> readFile(String path) throws IOException {
        FileReader fr = new FileReader(path);
        BufferedReader br = new BufferedReader(fr);
        String line;
        List<String> list = new java.util.ArrayList<>();

        while((line = br.readLine())!= null){
            list.addFirst(line);
        }
        return list;
    }

    public static HashMap<String,String> getDict(List<String> lines){
        HashMap<String,String> map = new HashMap<>();
        for(String line : lines){
            String[] objs = line.split("\\|");
            if(objs.length > 1){
               map.put(objs[0].toLowerCase().trim(),objs[1].toLowerCase().trim());
            }
        }
        return map;
    }

}
