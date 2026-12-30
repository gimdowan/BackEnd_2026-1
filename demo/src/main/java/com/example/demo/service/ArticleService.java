package com.example.demo.service;

import com.example.demo.dao.ArticleDao;
import com.example.demo.dao.BoardDao;
import com.example.demo.dao.MemberDao;
import com.example.demo.domain.Article;
import com.example.demo.dto.ArticleRequest;
import com.example.demo.dto.ArticleResponse;
import com.example.demo.exception.CustomException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ArticleService {

    private final ArticleDao articleDao;
    private final MemberDao memberDao;
    private final BoardDao boardDao;

    public ArticleService(ArticleDao articleDao, MemberDao memberDao, BoardDao boardDao) {
        this.articleDao = articleDao;
        this.memberDao = memberDao;
        this.boardDao = boardDao;
    }

    public List<ArticleResponse> findAll() {
        return articleDao.findAll().stream()
                .map(ArticleResponse::from)
                .toList();
    }

    public List<ArticleResponse> findAllByBoardId(Long boardId) {
        if (boardDao.findById(boardId) == null) {
            throw new CustomException(HttpStatus.NOT_FOUND, "존재하지 않는 게시판입니다.");
        }
        return articleDao.findAllByBoardId(boardId).stream()
                .map(ArticleResponse::from)
                .toList();
    }

    public ArticleResponse findById(Long id) {
        return ArticleResponse.from(getArticle(id));
    }

    @Transactional
    public ArticleResponse create(ArticleRequest request) {
        if (request.getAuthorId() == null || request.getBoardId() == null
                || request.getTitle() == null || request.getContent() == null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "작성자, 게시판, 제목, 내용은 필수 값입니다.");
        }
        validateMemberExists(request.getAuthorId());
        validateBoardExists(request.getBoardId());

        Article article = articleDao.save(new Article(
                request.getAuthorId(), request.getBoardId(), request.getTitle(), request.getContent()));
        return ArticleResponse.from(article);
    }

    @Transactional
    public ArticleResponse update(Long id, ArticleRequest request) {
        Article article = getArticle(id);
        Long authorId = (request.getAuthorId() != null) ? request.getAuthorId() : article.getAuthorId();
        Long boardId = (request.getBoardId() != null) ? request.getBoardId() : article.getBoardId();
        String title = (request.getTitle() != null) ? request.getTitle() : article.getTitle();
        String content = (request.getContent() != null) ? request.getContent() : article.getContent();

        validateMemberExists(authorId);
        validateBoardExists(boardId);

        article.update(authorId, boardId, title, content);
        return ArticleResponse.from(article);
    }

    @Transactional
    public void delete(Long id) {
        Article article = getArticle(id);
        articleDao.delete(article);
    }

    private Article getArticle(Long id) {
        Article article = articleDao.findById(id);
        if (article == null) {
            throw new CustomException(HttpStatus.NOT_FOUND, "존재하지 않는 게시물입니다.");
        }
        return article;
    }

    private void validateMemberExists(Long memberId) {
        if (memberDao.findById(memberId) == null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "존재하지 않는 사용자를 참조했습니다.");
        }
    }

    private void validateBoardExists(Long boardId) {
        if (boardDao.findById(boardId) == null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "존재하지 않는 게시판을 참조했습니다.");
        }
    }
}
