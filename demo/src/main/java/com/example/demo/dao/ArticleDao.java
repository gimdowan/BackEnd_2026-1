package com.example.demo.dao;

import com.example.demo.domain.Article;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ArticleDao {

    @PersistenceContext
    private EntityManager em;

    public List<Article> findAll() {
        return em.createQuery("SELECT a FROM Article a ORDER BY a.id", Article.class)
                .getResultList();
    }

    public List<Article> findAllByBoardId(Long boardId) {
        return em.createQuery(
                        "SELECT a FROM Article a WHERE a.boardId = :boardId ORDER BY a.id", Article.class)
                .setParameter("boardId", boardId)
                .getResultList();
    }

    public Article findById(Long id) {
        return em.find(Article.class, id);
    }

    public Article save(Article article) {
        em.persist(article);
        return article;
    }

    public void delete(Article article) {
        em.remove(article);
    }

    public boolean existsByAuthorId(Long authorId) {
        Long count = em.createQuery(
                        "SELECT COUNT(a) FROM Article a WHERE a.authorId = :authorId", Long.class)
                .setParameter("authorId", authorId)
                .getSingleResult();
        return count > 0;
    }

    public boolean existsByBoardId(Long boardId) {
        Long count = em.createQuery(
                        "SELECT COUNT(a) FROM Article a WHERE a.boardId = :boardId", Long.class)
                .setParameter("boardId", boardId)
                .getSingleResult();
        return count > 0;
    }
}
