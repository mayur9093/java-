package filehandling;
import java.io.FileWriter;
import java.io.IOException;
public class FileWriterExample {
    public FileWriterExample(){
    }
    public static void main(String[] args) {
        try (FileWriter fw = new FileWriter("filehandling/data.txt", false)) {
            fw.write("\n");
            fw.write("mayur,20,85\n");
            fw.write("sunny,30,95\n");
            fw.write("hi my name is mayur and i am java backend developer and my first job was paying me around 12 lpa and iam very talanted");
            fw.close();
            System.out.println("done");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}