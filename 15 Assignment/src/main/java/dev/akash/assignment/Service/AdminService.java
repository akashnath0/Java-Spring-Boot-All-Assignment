package dev.akash.assignment.Service;

import dev.akash.assignment.Entity.Note;
import dev.akash.assignment.Exception.ResourceNotFoundException;
import dev.akash.assignment.Repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminService {

    private final NoteRepository repository;

    public List<Note> showAllNotesGlobally() {
        log.info("Admin Action : Fetching all notes globally.");
        return repository.findAll();
    }

    public void deleteNoteGlobally(Long id) {
        log.info("Admin Action : Attempting to delete note with id {}.", id);

        if(!repository.existsById(id)) {
            throw new ResourceNotFoundException("Note not found with id : " + id);
        }

        repository.deleteById(id);

        log.info("Admin Action : Successfully deleted note with id {}.", id);
    }
}
