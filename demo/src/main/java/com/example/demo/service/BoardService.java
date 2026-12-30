package com.example.demo.service;

import com.example.demo.dao.ArticleDao;
import com.example.demo.dao.BoardDao;
import com.example.demo.domain.Board;
import com.example.demo.dto.BoardRequest;
import com.example.demo.dto.BoardResponse;
import com.example.demo.exception.CustomException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BoardService {

    private final BoardDao boardDao;
    private final ArticleDao articleDao;

    public BoardService(BoardDao boardDao, ArticleDao articleDao) {
        this.boardDao = boardDao;
        this.articleDao = articleDao;
    }

    public BoardResponse findById(Long id) {
        return BoardResponse.from(getBoard(id));
    }

    @Transactional
    public BoardResponse create(BoardRequest request) {
        if (request.getName() == null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "게시판 이름은 필수 값입니다.");
        }
        Board board = boardDao.save(new Board(request.getName()));
        return BoardResponse.from(board);
    }

    @Transactional
    public BoardResponse update(Long id, BoardRequest request) {
        Board board = getBoard(id);
        if (request.getName() == null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "게시판 이름은 필수 값입니다.");
        }
        board.update(request.getName());
        return BoardResponse.from(board);
    }

    @Transactional
    public void delete(Long id) {
        Board board = getBoard(id);
        if (articleDao.existsByBoardId(id)) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "게시물이 있는 게시판은 삭제할 수 없습니다.");
        }
        boardDao.delete(board);
    }

    private Board getBoard(Long id) {
        Board board = boardDao.findById(id);
        if (board == null) {
            throw new CustomException(HttpStatus.NOT_FOUND, "존재하지 않는 게시판입니다.");
        }
        return board;
    }
}
