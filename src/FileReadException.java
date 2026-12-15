public class FileReadException extends Exception{
    FileReadException(){
        String message = "Произошла ошибка чтения файла. Файл не найден, либо удален, либо перемещен или к нему нет доступа";
        super(message);
    }
}
