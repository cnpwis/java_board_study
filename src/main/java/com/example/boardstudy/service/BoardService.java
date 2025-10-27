package com.example.boardstudy.service;

import com.example.boardstudy.entity.Board;
import com.example.boardstudy.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BoardService {
    
    @Autowired
    private BoardRepository boardRepository;
    
    // 모든 게시글 조회
    public List<Board> getAllBoards() {
        return boardRepository.findAll();
    }
    
    // ID로 게시글 조회
    public Optional<Board> getBoardById(Long id) {
        return boardRepository.findById(id);
    }
    
    // 게시글 저장
    public Board saveBoard(Board board) {
        return boardRepository.save(board);
    }
    
    // 게시글 수정
    public Board updateBoard(Long id, Board boardDetails) {
        Optional<Board> optionalBoard = boardRepository.findById(id);
        if (optionalBoard.isPresent()) {
            Board board = optionalBoard.get();
            board.setTitle(boardDetails.getTitle());
            board.setContent(boardDetails.getContent());
            board.setAuthor(boardDetails.getAuthor());
            return boardRepository.save(board);
        }
        return null;
    }
    
    // 게시글 삭제
    public boolean deleteBoard(Long id) {
        if (boardRepository.existsById(id)) {
            boardRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // 제목으로 검색
    public List<Board> searchByTitle(String title) {
        return boardRepository.findByTitleContaining(title);
    }
    
    // 작성자로 검색
    public List<Board> searchByAuthor(String author) {
        return boardRepository.findByAuthorContaining(author);
    }
    
    // 제목 또는 내용으로 검색
    public List<Board> searchByTitleOrContent(String keyword) {
        return boardRepository.findByTitleContainingOrContentContaining(keyword, keyword);
    }
}
