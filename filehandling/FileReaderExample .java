package filehandling;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
class FileReaderExample  {
    public static void main(String[] args) {
        try (BufferedReader br= new BufferedReader(new FileReader("filehandling/data.txt"))){
            String line;
            while ((line=br.readLine())!= null) {
                    System.out.println(line);
            }
            br.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
