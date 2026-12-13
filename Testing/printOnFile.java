import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class printOnFile {
  public void createFile(String str) {
    try {
      File create = new File("/file.txt"); // TO RUN MUST CHANGE ROUTE TO CURRENT FILE LOCATION
      if (create.createNewFile()) {
        writeFile(str);
      } else {
      writeFile(str);
      }
    } catch (IOException e) {
      System.out.println("An error occurred.");
    }
  }

  public void writeFile(String str) {
    try {
      FileWriter write = new FileWriter("/file.txt"); // TO RUN MUST CHANGE ROUTE
      write.write(str);
      write.close();
    } catch (IOException e) {
      System.out.println("An error occurred.");
    }
  }
}