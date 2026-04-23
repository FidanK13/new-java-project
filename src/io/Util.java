package io;

import java.io.File;

public class Util {

    // 1. Package yaratmaq
    public static void createPackage(String parentPath, String packageName) {
        File dir = new File(parentPath, packageName);
        if (dir.exists()) {
            System.out.println("Package already exists");
        } else {
            boolean created = dir.mkdir();
            System.out.println(created ? "Package is created" : "Package couldn't be created");
        }
    }

    // 2. Ich-Iche folderler yaratmaq
    public static void createNestedFolders(String path) {
        File dir = new File(path);
        boolean created = dir.mkdirs();
        System.out.println(created ? "Nested folders created" : "Nested folders couldn't be created");
    }

    // 3. Ierarxiyani cap etmek
    public static void printHierarchy(File folder, String indent) {
        if (folder.exists() && folder.isDirectory()) {
            System.out.println(indent + folder.getName());

            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        printHierarchy(file, indent + "  ");
                    } else {
                        System.out.println(indent + "  " + file.getName());
                    }
                }
            }
        }
    }

    // 4. Folder boshdursa silmek
    public static void deleteFolder(String path) {
        File dir = new File(path);

        if (!dir.exists()) {
            System.out.println("Folder doesn't exist");
            return;
        }

        if (dir.isDirectory() && dir.list().length > 0) {
            System.out.println("Folder isn't empty");
        } else {
            boolean deleted = dir.delete();
            System.out.println(deleted ? "Folder was deleted" : "Folder wasn't deleted");
        }
    }
}