package com.example.notesmcp.controller;

import com.example.notesmcp.service.NoteService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.List;

@Component
public class McpToolController {

    private final NoteService noteService;

    public McpToolController(NoteService noteService) {
        this.noteService = noteService;
    }

    @Tool(description = "Returns a list of all available note file names in the /notes folder.")
    public List<String> list_notes() throws IOException {
        return noteService.getAllNoteNames();
    }

    @Tool(description = "Reads the full content of a specific note file.")
    public String read_note(String fileName) throws IOException {
        return noteService.getNoteContent(fileName);
    }

    @Tool(description = "Searches for a keyword inside all notes and returns matching filenames and snippets.")
    public String search_notes(String query) throws IOException {
        return noteService.searchNotes(query);
    }
}
