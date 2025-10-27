package com.example.boardstudy.repository;

import com.example.boardstudy.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    
    // 제목으로 검색
    List<Board> findByTitleContaining(String title);
    
    // 작성자로 검색
    List<Board> findByAuthorContaining(String author);
    
    // 제목 또는 내용으로 검색
    List<Board> findByTitleContainingOrContentContaining(String title, String content);
}
