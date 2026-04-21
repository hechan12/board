package com.boot.board.model;

import java.time.LocalDateTime;

public class Board {

    private Long board_no;         // 게시글 번호 (PK)
    private String title;          // 제목
    private String content;        // 내용
    private String writer;         // 작성자
    private int viewCount;         // 조회수
    private LocalDateTime createdAt; // 작성일
    private String filename;       // 서버 저장 파일명
    private String originalName;   // 업로드 원본 파일명

    // getter / setter
    public Long getBoard_no() { return board_no; }
    public void setBoard_no(Long board_no) { this.board_no = board_no; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getWriter() { return writer; }
    public void setWriter(String writer) { this.writer = writer; }

    public int getViewCount() { return viewCount; }
    public void setViewCount(int viewCount) { this.viewCount = viewCount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }

    public String getOriginalName() { return originalName; }
    public void setOriginalName(String originalName) { this.originalName = originalName; }
}