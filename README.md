# Spring Boot CRUD 게시판

초보자를 위한 기본적인 Spring Boot CRUD 게시판 프로젝트입니다.

## 기술 스택
- **Spring Boot 3.2.0**
- **Java 17**
- **H2 Database** (인메모리)
- **Spring Data JPA**
- **Thymeleaf** (템플릿 엔진)
- **Bootstrap 5** (UI)

## 주요 기능
- ✅ 게시글 목록 조회
- ✅ 게시글 상세 조회
- ✅ 게시글 작성
- ✅ 게시글 수정
- ✅ 게시글 삭제
- ✅ 게시글 검색 (제목, 내용)

## 프로젝트 구조
```
src/main/java/com/example/boardstudy/
├── entity/
│   └── Board.java              # 게시글 엔티티
├── repository/
│   └── BoardRepository.java    # 데이터 접근 계층
├── service/
│   └── BoardService.java       # 비즈니스 로직
├── controller/
│   ├── BoardController.java    # 게시판 컨트롤러
│   └── HomeController.java     # 홈 컨트롤러
└── BoardStudyApplication.java  # 메인 애플리케이션

src/main/resources/
├── templates/board/
│   ├── list.html              # 게시글 목록
│   ├── detail.html            # 게시글 상세
│   ├── write.html             # 게시글 작성
│   └── edit.html              # 게시글 수정1
└── application.properties     # 설정 파일
```

## 실행 방법

### 1. 프로젝트 실행
```bash
# Maven으로 실행
mvn spring-boot:run

# 또는 IDE에서 BoardStudyApplication.java 실행
```

### 2. 웹 브라우저 접속
- **게시판**: http://localhost:8080/board/list
- **H2 콘솔**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: (비어있음)

## API 엔드포인트
| 메서드 | URL | 설명 |
|--------|-----|------|
| GET | `/` | 홈 (게시판 목록으로 리다이렉트) |
| GET | `/board/list` | 게시글 목록 |
| GET | `/board/detail/{id}` | 게시글 상세 |
| GET | `/board/write` | 게시글 작성 폼 |
| POST | `/board/write` | 게시글 작성 처리 |
| GET | `/board/edit/{id}` | 게시글 수정 폼 |
| POST | `/board/edit/{id}` | 게시글 수정 처리 |
| GET | `/board/delete/{id}` | 게시글 삭제 |
| GET | `/board/search` | 게시글 검색 |

## 학습 포인트
1. **Spring Boot 기본 구조** 이해
2. **JPA/Hibernate**를 통한 데이터베이스 연동
3. **MVC 패턴** 적용
4. **Thymeleaf** 템플릿 엔진 사용
5. **RESTful API** 설계
6. **CRUD** 기본 동작 구현

## 다음 단계 (고급 기능)
- 페이징 처리
- 파일 업로드
- 댓글 기능
- 사용자 인증/권한
- API 버전 관리
- 예외 처리 개선
