import java.util.*;

public class Dict {
    private final HashMap<String, String> dictonary;

    public Dict(HashMap<String, String> map) {
        dictonary = map;
    }





    private HashMap<String, String> translateText(String text, boolean isSingle) {
        // "test incover proverka";
        // test incover | proverka
        // proverka
        HashMap<String, String> complitedWords = new HashMap<String, String>();
        String prepareText = text.replaceAll("(,|\\.|:|;|\\?)", " ").trim();


        for (var keys : dictonary.entrySet()) {
            if (keys.getKey().contains(prepareText)) {
                complitedWords.put(keys.getKey(), keys.getValue());
            }
        }
        return complitedWords;


    }

    private Queue<String> createQueue(String[] arr) {
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.addAll(Arrays.asList(arr));
        return queue;
    }

    public String translateAll(String text) {
        String[] words = text.split(" ");
        Queue<String> queue = createQueue(words);
        StringBuilder src = new StringBuilder();
        HashMap<String, String> resws;
        StringBuilder translateWords = new StringBuilder();
        while (!queue.isEmpty()) {
            String str = String.join(" ",queue);
            String fExpression = queue.poll();
            src.append(fExpression + " ");
            resws = translateText(src.toString(), false);
            if (resws.isEmpty()) {
                translateWords.append(fExpression + " ");
            }else{
                int max = 0;
                int countdelete = 0;
                for(var el : resws.entrySet()){
                    if(el.getKey().split(" ").length > max){
                        if(str.toString().replaceAll("(,|\\.|:|;|\\?)", " ").trim().indexOf(el.getKey())==0){
                            translateWords.append(el.getValue() + " ");
                            countdelete = el.getKey().split(" ").length;

                            str = String.join(" ",queue);
                            max = el.getKey().split(" ").length;
                        }
                    }
                }
                src.setLength(0);
                for (int i = 1; i < countdelete;i++){

                    queue.poll();
                }
            }




        }

        return translateWords.toString();

    }
}
