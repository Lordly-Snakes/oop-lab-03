import java.util.*;

public class Dict {
    private final HashMap<String,String> dictonary;

    public Dict(HashMap<String,String> map){
        dictonary = map;
        maxCountWord = 0;
        for(var keys : dictonary.keySet()){
            int countWord = keys.split(" ").length;

            if(countWord > maxCountWord){
                maxCountWord = countWord;
            }
        }
    }

    private int maxCountWord;

    private String getTranslate(String src){

        src = dictonary.getOrDefault(src.toLowerCase().trim(),src);
        return src;
    }

    private ArrayList<Map.Entry<String,String>> translateText(String text) {
        return translateText(text, false);
    }

    private ArrayList<Map.Entry<String,String>> translateText(String text, boolean isSingle){
        // "test incover proverka";
        // test incover | proverka
        // proverka
        ArrayList<Map.Entry<String,String>> complitedWords = new ArrayList<>();
        String prepareText =text.replaceAll("(,|\\.|:|;|\\?)"," ").trim();
        if(isSingle){
            if(dictonary.keySet().contains(prepareText)){
                complitedWords.add(Map.entry(prepareText,dictonary.get(prepareText)));
            }

            return complitedWords;
        }



        for(var keys : dictonary.entrySet()){
            if(keys.getKey().contains(prepareText)){
                complitedWords.add(keys);
            }
        }
        return complitedWords;


    }

//    private String createExpression(String[] words, int iEnd){
//
//        for(int j =0; j < words.length; j++){
//            test += words[j];
//            if(".,?()!".contains(words[j])){
//                iplus = j+1;
//                break;
//            }
//
//        }
//        return test;
//
//    }

    private int trn(String text,String[] words,List<String> resList){
       return trn(text,words, resList,false,0);
    }

    private int trn(String text,String[] words,List<String> resList,boolean isSingle,int count){
        System.out.println(count);
        var ws = translateText(text,isSingle);
        // test | тест ; test proverka | тест пройден
        if(ws.isEmpty()){
            resList.add(text);

        }else if(ws.size() == 1){
            resList.add( ws.getFirst().getValue());
        }else{
            String res = "";
            StringBuilder test = new StringBuilder();
            for (String word : words) {
                test.append(word + " ");
                if (".,?()!".contains(word)) {
                    break;
                }
            }

            trn(test.toString(),words,resList,true,count+1);

        }
        return count;
    }

    public String translateAll(String text){
        StringBuilder out = new StringBuilder();
        String src = text;

        String[] words =  text.split(" ");
        List<String> translateWords = new ArrayList<>();
        for(int i =0; i < words.length; i++){
            int icount = trn(words[i],words,translateWords);
            if(i < icount)
                i = i + icount + 1;

//            var ws = translateText(words[i]);
//            if(ws.isEmpty()){
//                translateWords[i] = words[i];
//            }else if(ws.size() == 1){
//                translateWords[i] = ws.getFirst().getValue();
//            }else{
//                int c = ws.size();
//                int iplus = words.length;
//                while(iplus > 1){
//                    String test = "";
//                    for(int j =0; j < words.length; j++){
//                        iplus = j+1;
//                        test += words[j];
//                        if(".,?()!".contains(words[j])){
//                            break;
//                        }
//                    }
//
////                    translateWords[i] = translateAll(test);
//                    iplus--;
//                    c =- 1;
//                }
//            }

        }



//        do {
//            String res = translateText(src);
//            int space = text.indexOf(src) + src.length();
//
//
//            if(res != null){
//                out.append(res);
//                out.append(" ");
//                int t = text.lastIndexOf(src);
//                src = text.substring(t + src.length()).trim();
//            }else{
//                int lastSpace = src.lastIndexOf(" ");
//                if(lastSpace > 0) {
//                    src = src.substring(0, lastSpace);
//                }
//                else{
//                    out.append(src);
//                    out.append(" ");
//                    src = text.substring(space).trim();
//                }
//            }
//            System.out.println(res);
//        }while (!src.isEmpty());
        return String.join(" ",translateWords);
    }
}
