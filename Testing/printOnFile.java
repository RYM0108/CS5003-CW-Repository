//package com.mycompany.bank;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class printOnFile {
  public void createFile(String str) {
    try {
      File create = new File("./file.txt");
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
      try (FileWriter write = new FileWriter("./file.txt")) {
        write.write(str);
      }
    } catch (IOException e) {
      System.out.println("An error occurred.");
    }
  }
}