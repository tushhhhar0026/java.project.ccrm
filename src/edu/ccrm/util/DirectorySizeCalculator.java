package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class DirectorySizeCalculator {

    // Recursive method to calculate directory size
    public static long calculateSize(Path path) {
        if (!Files.exists(path)) return 0;

        if (Files.isRegularFile(path)) {
            try {
                return Files.size(path);
            } catch (IOException e) {
                System.err.println("Cannot get size of file: " + path);
                return 0;
            }
        }

        // Recursively sum the size of files in the directory
        try (Stream<Path> stream = Files.list(path)) {
            return stream.mapToLong(DirectorySizeCalculator::calculateSize).sum();
        } catch (IOException e) {
            System.err.println("Cannot list directory: " + path);
            return 0;
        }
    }
}