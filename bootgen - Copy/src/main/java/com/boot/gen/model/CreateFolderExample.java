package com.boot.gen.model;

import java.io.File;

public class CreateFolderExample {
    public static void main(String[] args) {
        File folder = new File("src/main/java"); // relative path
        boolean created = folder.mkdirs();       // creates directory + parent folders

        if (created) {
            System.out.println("Folder created successfully!");
        } else {
            System.out.println("Folder already exists or failed to create.");
        }
    }
}
