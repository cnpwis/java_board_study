package com.example.boardstudy.controller;

import com.example.boardstudy.entity.Board;
import com.example.boardstudy.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/board")
public class BoardController {
    
    @Autowired
    private BoardService boardService;
    
    // 게시글 목록 조회
    @GetMapping("/list")
    public String boardList(Model model) {
        List<Board> boards = boardService.getAllBoards();
        model.addAttribute("boards", boards);
        return "board/list";
    }
    
    // 게시글 상세 조회
    @GetMapping("/detail/{id}")
    public String boardDetail(@PathVariable Long id, Model model) {
        Optional<Board> board = boardService.getBoardById(id);
        if (board.isPresent()) {
            model.addAttribute("board", board.get());
            return "board/detail";
        } else {
            return "redirect:/board/list";
        }
    }
    
    // 게시글 작성 폼
    @GetMapping("/write")
    public String boardWriteForm(Model model) {
        model.addAttribute("board", new Board());
        return "board/write";
    }
    
    // 게시글 작성 처리
    @PostMapping("/write")
    public String boardWrite(@ModelAttribute Board board) {
        boardService.saveBoard(board);
        return "redirect:/board/list";
    }
    
    // 게시글 수정 폼
    @GetMapping("/edit/{id}")
    public String boardEditForm(@PathVariable Long id, Model model) {
        Optional<Board> board = boardService.getBoardById(id);
        if (board.isPresent()) {
            model.addAttribute("board", board.get());
            return "board/edit";
        } else {
            return "redirect:/board/list";
        }
    }
    
    // 게시글 수정 처리
    @PostMapping("/edit/{id}")
    public String boardEdit(@PathVariable Long id, @ModelAttribute Board board) {
        boardService.updateBoard(id, board);
        return "redirect:/board/detail/" + id;
    }
    
    // 게시글 삭제
    @GetMapping("/delete/{id}")
    public String boardDelete(@PathVariable Long id) {
        boardService.deleteBoard(id);
        return "redirect:/board/list";
    }
    
    // 게시글 검색
    @GetMapping("/search")
    public String boardSearch(@RequestParam String keyword, Model model) {
        List<Board> boards = boardService.searchByTitleOrContent(keyword);
        model.addAttribute("boards", boards);
        model.addAttribute("keyword", keyword);
        return "board/list";
    }
}
