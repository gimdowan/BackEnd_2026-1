package com.example.demo.controller;

import com.example.demo.service.ArticleService;
import com.example.demo.domain.Board;
import com.example.demo.dao.BoardDao;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PostController {

    private final ArticleService articleService;
    private final BoardDao boardDao;

    public PostController(ArticleService articleService, BoardDao boardDao) {
        this.articleService = articleService;
        this.boardDao = boardDao;
    }

    @GetMapping("/posts")
    public String posts(@RequestParam Long boardId, Model model) {
        Board board = boardDao.findById(boardId);
        model.addAttribute("boardName", board == null ? "존재하지 않는 게시판" : board.getName());
        model.addAttribute("articles", articleService.findAllByBoardId(boardId));
        return "posts";
    }
}
