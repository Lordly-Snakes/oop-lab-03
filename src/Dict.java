import java.util.HashMap;
import java.util.Objects;

public class Dict {
    private final HashMap<String,String> dictonary;

    public Dict(HashMap<String,String> map){
        dictonary = map;
    }

    public String getTranslate(String src){

        src = dictonary.getOrDefault(src.toLowerCase().trim(),src);
        return src;
    }

    public String translateText(String text){
        // "test incover proverka";
        // test incover | proverka
        // proverka
        String out = getTranslate(text);

        if(Objects.equals(out, text)){
            return null;
        }
        return out;


    }

    public String translateAll(String text){
        StringBuilder out = new StringBuilder();
        String src = text;

        while (!src.isEmpty()){
            String res = translateText(src);
            int space = text.indexOf(src) + src.length();
            if(res != null){
                out.append(res);
                out.append(" ");
                int t = text.lastIndexOf(src);
                src = text.substring(t + src.length()).trim();
            }else{
                int lastSpace = src.lastIndexOf(" ");
                if(lastSpace > 0) {
                    src = src.substring(0, lastSpace);
                    System.out.println(lastSpace);
                }
                else{
                    out.append(src);
                    out.append(" ");
                    src = text.substring(space).trim();
                }
            }
        }
        return out.toString();
    }
}
