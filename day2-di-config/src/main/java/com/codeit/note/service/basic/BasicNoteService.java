package com.codeit.note.service.basic;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import com.codeit.note.service.NoteService;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor // final 필드를 받는 생성자를 Lombok이 만들어 줍니다.
public class BasicNoteService implements NoteService {

    private final NoteRepository noteRepository;
    private final Clock clock;

    @Override
    public Note create(String title, String content) {
        return noteRepository.save(new Note(title, content, Instant.now(clock)));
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
