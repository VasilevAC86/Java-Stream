import java.io.*;

//TIP Чтобы <b>запустить</b> код, нажмите <shortcut actionId="Run"/> или
// нажмите на значок <icon src="AllIcons.Actions.Execute"/> в поле.
public class Main {
    public static void main(String[] args) {
//        String fileName = "test.txt";
//        String fullName = ""; // Полный путь
//        String dirName = System.getProperty("user.dir");
//        fullName = dirName + File.separator + fileName; // separator - символ прямого или обратного слэша в зависимости от платформы
//        System.out.println("File path :" + fullName);
//        File file = new File(fullName);
//
//        //Чтобы создать файл по пути
//        if(!file.exists()){
//            try {
//                if(file.createNewFile()){
//                    System.out.println("file created");
//                }
//            }
//            catch (IOException ex){
//                System.out.println("Ошибка");
//            }
 //       }
        // Перезапись содержимого файла и одного файла в другой
        InputStream in = null; // Поток ввода
        OutputStream out = null; // Поток вывода
        byte[] buffer = null; // байтовый поток

        try{
            in = new FileInputStream(new File("test.txt"));
            buffer = new byte[in.available()];
            in.read(buffer); // Читаем байты
            File file = new File("outputFile.tmp");
            out = new FileOutputStream(file);
            out.write(buffer);
        }
        catch (IOException ex){

        }
    }
}