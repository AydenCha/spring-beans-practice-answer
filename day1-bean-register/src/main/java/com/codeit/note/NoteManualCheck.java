package com.codeit.note;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.jcf.JcfNoteRepository;
import com.codeit.note.service.NoteService;
import com.codeit.note.service.basic.BasicNoteService;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

// Spring 없이 BasicNoteService를 직접 조립해 확인하는 프로그램입니다.
// 진짜 시계 대신 시각이 멈춘 Clock(Stub)을 넣으면 createdAt을 미리 알 수 있습니다.
public class NoteManualCheck {

    public static void main(String[] args) {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-12-08T08:00:00Z"), ZoneOffset.UTC);
        NoteService noteService = new BasicNoteService(new JcfNoteRepository(), fixedClock);

        Note note = noteService.create("시각 고정", "Stub Clock");
        System.out.println("createdAt: " + note.getCreatedAt());
        System.out.println("고정한 시각과 같은가? " + (note.getCreatedAt() == fixedClock.millis()));
    }
}
