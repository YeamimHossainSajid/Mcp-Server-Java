package com.example.notesmcp.util;

import org.springframework.stereotype.Component;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class FileUtil {
    private final Path notesPath = Paths.get("notes");

    public FileUtil() throws IOException {
        if (!Files.exists(notesPath)) {
            Files.createDirectories(notesPath);
        }
    }

    public List<String> listFiles() throws IOException {
        try (Stream<Path> stream = Files.list(notesPath)) {
            return stream
                    .filter(file -> !Files.isDirectory(file))
                    .map(Path::getFileName)
                    .map(Path::toString)
                    .filter(name -> name.endsWith(".txt"))
                    .collect(Collectors.toList());
        }
    }

    public String readFile(String fileName) throws IOException {
        Path filePath = notesPath.resolve(fileName);
        if (!Files.exists(filePath) || Files.isDirectory(filePath)) {
            throw new IOException("File not found: " + fileName);
        }
        return Files.readString(filePath);
    }

    public Path getNotesPath() {
        return notesPath;
    }
}
