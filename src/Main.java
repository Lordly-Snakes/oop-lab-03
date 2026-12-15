import java.io.IOException;
import java.util.*;

class Program{
    static void main() {
        System.out.println("Чтение словаря");
        HashMap<String,String> js = new HashMap<>(Map.ofEntries());
        js.put("test","тест");
        List<String> list;
        try {
            list = ReaderHelper.readFile("dict.txt");
            js = ReaderHelper.getDict(list);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        String lineUser = "proverka test proverka incover test run";
        System.out.println("Режим перевода, введите строку");

        Dict d = new Dict(js);



        do{
            Scanner scanner = new Scanner(System.in);
            lineUser = scanner.nextLine().toLowerCase();
            System.out.println( d.translateAll(lineUser));
        }while (!Objects.equals(lineUser, ""));

    }
}