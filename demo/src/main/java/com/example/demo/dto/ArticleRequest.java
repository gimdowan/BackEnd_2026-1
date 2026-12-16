package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ArticleRequest {

    @JsonProperty("author_id")
    private Long authorId;

    @JsonProperty("board_id")
    @JsonAlias("boardId")
    private Long boardId;

    @JsonProperty("title")
    private String title;

    @JsonProperty("content")
    private String content;

    public Long getAuthorId() { return authorId; }
    public Long getBoardId() { return boardId; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
}
