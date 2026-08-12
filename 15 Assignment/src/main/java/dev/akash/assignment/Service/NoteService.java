package dev.akash.assignment.Service;

import dev.akash.assignment.Entity.Note;
import dev.akash.assignment.Exception.ResourceNotFoundException;
import dev.akash.assignment.Repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NoteService {

    private final NoteRepository repository;


    public Note createNote(Note note, String username) {
        log.info("Creating a new note for user : {}", username);
        note.setOwnerUsername(username);
        return repository.save(note);
    }

    public List<Note> showNotesForUser(String username) {
        log.info("Fetching all notes for user : {}", username);
        return repository.findByOwnerUsername(username);
    }


    public Note showNoteByIdForUser(Long id, String username) {
        log.info("Fetching note with id {} for user", id);
        return repository.findById(id).orElseThrow(()
                -> new ResourceNotFoundException("Note not found or you do not have permission to access it."));

    }


    public Note updateNoteByIdForUser(Long id, Note note) {

        log.info("Updating note with id {} for user : {}", id, note.getOwnerUsername());

        Note existingNote = repository.findById(id).orElseThrow(()
                -> new ResourceNotFoundException("Note not found or you do not have permission to access it."));

        existingNote.setTitle(note.getTitle());
        existingNote.setContent(note.getContent());

        return repository.save(existingNote);
    }


    public void deleteNoteByIdForUser(Long id, String username) {
        log.info("Deleting note with id {} for user", id);
        repository.deleteById(id);
        log.info("Successfully deleted note with id {}", id);
    }
}
