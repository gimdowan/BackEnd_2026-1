package com.example.demo.service;

import com.example.demo.domain.Article;
import com.example.demo.dao.ArticleDao;
import com.example.demo.dto.ArticleRequest;
import com.example.demo.dto.ArticleResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ArticleService {

    private final ArticleDao articleDao;

    public ArticleService(ArticleDao articleDao) {
        this.articleDao = articleDao;
    }

    public List<ArticleResponse> findAll() {
        return articleDao.findAll().stream()
                .map(ArticleResponse::from)
                .toList();
    }

    public List<ArticleResponse> findAllByBoardId(Long boardId) {
        return articleDao.findAllByBoardId(boardId).stream()
                .map(ArticleResponse::from)
                .toList();
    }

    public ArticleResponse findById(Long id) {
        Article article = articleDao.findById(id);
        if (article == null) {
            return null;
        }
        return ArticleResponse.from(article);
    }
    @Transactional
    public ArticleResponse create(ArticleRequest request) {
        Long id = articleDao.insert(request.getAuthorId(), request.getBoardId(),
                request.getTitle(), request.getContent());
        return findById(id);
    }
    @Transactional
    public ArticleResponse update(Long id, ArticleRequest request) {
        Article article = articleDao.findById(id);
        if (article == null) {
            return null;
        }
        Long boardId = (request.getBoardId() != null) ? request.getBoardId() : article.getBoardId();
        articleDao.update(id, boardId, request.getTitle(), request.getContent());
        return findById(id);
    }
    @Transactional
    public boolean delete(Long id) {
        return articleDao.delete(id) > 0;
    }
}
