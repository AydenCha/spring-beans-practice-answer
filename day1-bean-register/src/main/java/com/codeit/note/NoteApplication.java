package com.codeit.note;

import com.codeit.note.domain.Note;
import com.codeit.note.service.NoteService;
import java.time.Clock;
import java.util.Arrays;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class NoteApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(NoteApplication.class, args);

        // 1. 컨테이너에서 Service Bean 꺼내기 (new로 만들지 않습니다)
        NoteService noteService = context.getBean(NoteService.class);
        Note first = noteService.create("오늘 배운 것", "Bean은 컨테이너가 관리하는 객체");
        noteService.create("내일 할 것", "생성자 주입 복습");
        System.out.println("[노트 목록] " + noteService.findAll().size() + "개");
        System.out.println("첫 노트 조회: " + noteService.find(first.getId()));

        // 2. 같은 타입을 두 번 꺼내면 같은 객체인가? (싱글톤 확인)
        NoteService again = context.getBean(NoteService.class);
        System.out.println("같은 객체인가? " + (noteService == again));

        // 3. 이름에 note가 들어간 Bean과 Clock Bean 확인
        Arrays.stream(context.getBeanDefinitionNames())
                .filter(name -> name.toLowerCase().contains("note"))
                .forEach(name -> System.out.println("Bean 이름: " + name));
        System.out.println("Clock Bean: " + context.getBean(Clock.class));
    }
}
