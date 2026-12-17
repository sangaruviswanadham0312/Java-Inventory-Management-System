package com.inventory;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

class FileManager {
    static void saveData(Object data) throws IOException {
        File temp = new File("inventory-data.tmp");
        try(ObjectOutputStream oos = new ObjectOutputStream( new FileOutputStream(temp))) {
            oos.writeObject(data);
        }
        Files.move(temp.toPath(),
                new File("inventory-data.dat").toPath(),StandardCopyOption.REPLACE_EXISTING);
    }
    static Object loadData()
            throws IOException, ClassNotFoundException {
        File file = new File("inventory-data.dat");
        if(!file.exists()) {
            return null;
        }
        try(ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            return ois.readObject();
        }
    }
}