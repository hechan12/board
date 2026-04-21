package com.boot.board.model;

import java.time.LocalDateTime;

public class Comment {

    private Long comment_id;
    private Long board_no;
    private String content;
    private String writer;
    private LocalDateTime createdAt;

    public Long getComment_id() { return comment_id; }
    public void setComment_id(Long comment_id) { this.comment_id = comment_id; }

    public Long getBoard_no() { return board_no; }
    public void setBoard_no(Long board_no) { this.board_no = board_no; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getWriter() { return writer; }
    public void setWriter(String writer) { this.writer = writer; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}