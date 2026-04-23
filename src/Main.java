import io.Util;
import java.io.File;

public class Main {
    public static void main(String[] args) {

        String basePath = "C:/Users/fidan/Documents";

        // 1. io folder yaratmaq
        Util.createPackage(basePath, "io");

        // 2. io daxilinde yeni package yaratmaq
        Util.createPackage("C:/Users/fidan/Documents/io", "new package");

        // 3. nested folderler yaratmaq
        Util.createNestedFolders("C:/Users/fidan/Documents/io/a/b/c");

        // 4. ierarxiyani chap etmek
        Util.printHierarchy(new File("C:/Users/fidan/Documents/io"), "");

        // 5. folder silmek
        Util.deleteFolder("C:/Users/fidan/Documents/io/new package");

        // 6. gitde branch merge etmek uchun yeni line
        System.out.println("Git is set up");

    }
}