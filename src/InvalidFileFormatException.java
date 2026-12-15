public class InvalidFileFormatException extends Exception{
    InvalidFileFormatException(){
        String message = "Данные в файле нарушают формат: слово | перевод";
        super(message);
    }
}
