package dev.akash.assignment.Controller;

import dev.akash.assignment.Entity.Note;
import dev.akash.assignment.Service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note, Principal principal) {
        return ResponseEntity.ok(noteService.createNote(note, principal.getName()));
    }

    @GetMapping
    public ResponseEntity<List<Note>> showNotesForUser(Principal principal) {
        return ResponseEntity.ok(noteService.showNotesForUser(principal.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> showNoteByIdForUser(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(noteService.showNoteByIdForUser(id, principal.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNoteByIdForUser(@PathVariable Long id, @RequestBody Note note) {
        return ResponseEntity.ok(noteService.updateNoteByIdForUser(id, note));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNoteByIdForUser(@PathVariable Long id, Principal principal) {
        noteService.deleteNoteByIdForUser(id, principal.getName());
        return ResponseEntity.ok().build();

    }
}
