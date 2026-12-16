package com.example.demo.dao;

import com.example.demo.domain.Board;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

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
}
