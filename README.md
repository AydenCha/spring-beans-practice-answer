# Spring Beans 오후 자습 모범 답안

SB 17기 "Spring Beans의 이해와 사용" 토픽의 오후 자습(17:00~19:00) 모범 답안입니다.
Spring Boot 4.1.2, Java 21, Gradle(Groovy)로 확인했습니다.

두 자습은 12/7 "Spring Boot: 코드 레벨 아키텍처" 오후 자습(1)에서 만든 노트 앱에 이어서 진행합니다. 그 시작 상태는 [spring-boot-config-practice-answer](https://github.com/AydenCha/spring-boot-config-practice-answer)에 있습니다. 그래서 두 폴더 모두 그날 만든 프로필 설정(`application-dev.yaml`, `application-prod.yaml`), `static/index.html`, `BasicNoteService`의 로그 두 줄을 그대로 가지고 있습니다.

| 폴더 | 자습 | 내용 |
|---|---|---|
| `day1-bean-register` | 8. 오후 자습(1) | Bean 이름과 싱글톤 확인, `@Bean`으로 `Clock` 등록, Spring 없이 고정된 `Clock`(Stub)을 넣어 확인하는 `NoteManualCheck` |
| `day2-di-config` | 9. 오후 자습(2) | Lombok(`@Getter`, `@RequiredArgsConstructor`), `Instant`, 파일 저장소, `@ConfigurationProperties`, `@ConditionalOnProperty`로 저장소 고르기, `@PostConstruct` |

각 폴더는 따로 여는 Gradle 프로젝트입니다. IntelliJ에서 폴더를 열고 `NoteApplication`의 `main`을 실행하세요. 기본 프로필이 dev라서 콘솔에 `BasicNoteService`의 DEBUG, INFO 로그가 함께 나옵니다.
Spring Web 의존성 때문에 웹 서버(8080 포트)가 켜진 채로 남으므로, 결과를 확인한 뒤 정지 버튼으로 끕니다.

`day2-di-config`는 `application.yaml`의 `note.repository.type`을 `jcf` 또는 `file`로 바꿔 실행해 보세요.
`file`이면 프로젝트 폴더 아래 `.data/notes`에 노트가 저장되고, 다시 실행해도 남아 있습니다.
