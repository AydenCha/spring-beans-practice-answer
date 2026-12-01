package com.codeit.note.service.basic;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import com.codeit.note.service.NoteService;
import java.time.Clock;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class BasicNoteService implements NoteService {

    private final NoteRepository noteRepository;
    private final Clock clock;

    // 생성자가 하나뿐이면 @Autowired를 생략해도 Spring이 이 생성자로 주입합니다.
    public BasicNoteService(NoteRepository noteRepository, Clock clock) {
        this.noteRepository = noteRepository;
        this.clock = clock;
    }

    @Override
    public Note create(String title, String content) {
        return noteRepository.save(new Note(title, content, clock.millis()));
    }

    @Override
    public Note find(UUID id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("노트가 없습니다: " + id));
    }

    @Override
    public List<Note> findAll() {
        return noteRepository.findAll();
    }

    @Override
    public void delete(UUID id) {
        noteRepository.deleteById(id);
    }
}
