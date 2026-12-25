//package utils;
//
//import java.nio.file.Files;
//import java.nio.file.Paths;
//
//public class FileUtils {
//
//    public static String readFile(String filePath) {
//        try {
//            return new String(Files.readAllBytes(Paths.get(filePath)));
//        } catch (Exception e) {
//            throw new RuntimeException("File read error: " + filePath);
//        }
//    }
//}
//
package utils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class FileUtils {

    public static String readFile(String fileName) {

        try (
            InputStream is =
                FileUtils.class
                         .getClassLoader()
                         .getResourceAsStream(fileName)
        ) {

            if (is == null) {
                throw new RuntimeException(
                    "File not found : " + fileName
                );
            }

            byte[] bytes = is.readAllBytes();

            return new String(
                bytes,
                StandardCharsets.UTF_8
            );

        } catch (Exception e) {

            throw new RuntimeException(
                "File read error : " + fileName,
                e
            );
        }
    }
}
