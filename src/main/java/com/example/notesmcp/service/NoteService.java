package com.example.notesmcp.service;

import com.example.notesmcp.util.FileUtil;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class NoteService {
    private final FileUtil fileUtil;

    public NoteService(FileUtil fileUtil) {
        this.fileUtil = fileUtil;
    }

    public List<String> getAllNoteNames() throws IOException {
        return fileUtil.listFiles();
    }

    public String getNoteContent(String fileName) throws IOException {
        return fileUtil.readFile(fileName);
    }

    public String searchNotes(String query) throws IOException {
        List<String> files = fileUtil.listFiles();
        StringBuilder results = new StringBuilder();
        String lowerQuery = query.toLowerCase();

        for (String fileName : files) {
            String content = fileUtil.readFile(fileName);
            if (content.toLowerCase().contains(lowerQuery)) {
                results.append("File: ").append(fileName).append("\n");
                
                // Extract a simple snippet
                int index = content.toLowerCase().indexOf(lowerQuery);
                int start = Math.max(0, index - 50);
                int end = Math.min(content.length(), index + lowerQuery.length() + 50);
                String snippet = content.substring(start, end).replace("\n", " ");
                
                results.append("...").append(snippet).append("...\n\n");
            }
        }

        return results.length() > 0 ? results.toString() : "No matches found.";
    }
}
