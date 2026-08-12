package dev.akash.assignment.Controller;

import dev.akash.assignment.Entity.Note;
import dev.akash.assignment.Service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/notes")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping
    public ResponseEntity<List<Note>> showAllNotesGlobally() {
        return ResponseEntity.ok(adminService.showAllNotesGlobally());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNoteGlobally(@PathVariable Long id) {
        adminService.deleteNoteGlobally(id);

        return ResponseEntity.ok().build();
    }
}
