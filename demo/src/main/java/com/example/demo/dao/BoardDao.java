package com.example.demo.dao;

import com.example.demo.domain.Board;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class BoardDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Board> boardRowMapper = (rs, rowNum) -> {
        Board board = new Board(rs.getString("name"));
        board.setId(rs.getLong("id"));
        return board;
    };

    public BoardDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Board findById(Long id) {
        String sql = "SELECT * FROM board WHERE id = ?";
        List<Board> result = jdbcTemplate.query(sql, boardRowMapper, id);
        return result.isEmpty() ? null : result.get(0);
    }

    public Long insert(String name) {
        String sql = "INSERT INTO board (name) VALUES (?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            return ps;
        }, keyHolder);
        return keyHolder.getKey().longValue();
    }

    public int update(Long id, String name) {
        String sql = "UPDATE board SET name = ? WHERE id = ?";
        return jdbcTemplate.update(sql, name, id);
    }

    public int delete(Long id) {
        String sql = "DELETE FROM board WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
