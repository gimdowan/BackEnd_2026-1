package com.example.demo.dao;

import com.example.demo.domain.Article;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class ArticleDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Article> articleRowMapper = (rs, rowNum) -> new Article(
            rs.getLong("id"),
            rs.getLong("author_id"),
            rs.getLong("board_id"),
            rs.getString("title"),
            rs.getString("content"),
            rs.getTimestamp("created_date").toLocalDateTime(),
            rs.getTimestamp("modified_date").toLocalDateTime()
    );

    public ArticleDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Article> findAll() {
        String sql = "SELECT * FROM article ORDER BY id";
        return jdbcTemplate.query(sql, articleRowMapper);
    }

    public List<Article> findAllByBoardId(Long boardId) {
        String sql = "SELECT * FROM article WHERE board_id = ? ORDER BY id";
        return jdbcTemplate.query(sql, articleRowMapper, boardId);
    }

    public Article findById(Long id) {
        String sql = "SELECT * FROM article WHERE id = ?";
        List<Article> result = jdbcTemplate.query(sql, articleRowMapper, id);
        return result.isEmpty() ? null : result.get(0);
    }

    public Long insert(Long authorId, Long boardId, String title, String content) {
        String sql = "INSERT INTO article (author_id, board_id, title, content) VALUES (?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, authorId);
            ps.setLong(2, boardId);
            ps.setString(3, title);
            ps.setString(4, content);
            return ps;
        }, keyHolder);
        return keyHolder.getKey().longValue();
    }

    public int update(Long id, Long authorId, Long boardId, String title, String content) {
        String sql = "UPDATE article SET author_id = ?, board_id = ?, title = ?, content = ? WHERE id = ?";
        return jdbcTemplate.update(sql, authorId, boardId, title, content, id);
    }

    public int delete(Long id) {
        String sql = "DELETE FROM article WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    public boolean existsByAuthorId(Long authorId) {
        String sql = "SELECT COUNT(*) FROM article WHERE author_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, authorId);
        return count != null && count > 0;
    }

    public boolean existsByBoardId(Long boardId) {
        String sql = "SELECT COUNT(*) FROM article WHERE board_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, boardId);
        return count != null && count > 0;
    }
}
