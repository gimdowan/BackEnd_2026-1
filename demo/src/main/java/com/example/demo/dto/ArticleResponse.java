package com.example.demo.dto;

import com.example.demo.domain.Article;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public record ArticleResponse(
        Long id,
        @JsonProperty("author_id") Long authorId,
        @JsonProperty("board_id") Long boardId,
        String title,
        String content,
        @JsonProperty("created_date") @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime createdDate,
        @JsonProperty("modified_date") @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime modifiedDate
) {
    public static ArticleResponse from(Article article) {
        return new ArticleResponse(
                article.getId(),
                article.getAuthorId(),
                article.getBoardId(),
                article.getTitle(),
                article.getContent(),
                article.getCreatedDate(),
                article.getModifiedDate()
        );
    }
}
