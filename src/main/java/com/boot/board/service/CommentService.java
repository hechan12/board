package com.boot.board.service;

import com.boot.board.mapper.CommentMapper;
import com.boot.board.model.Comment;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentService {

    private final CommentMapper mapper;

    public CommentService(CommentMapper mapper) {
        this.mapper = mapper;
    }

    public List<Comment> findByBoardNo(Long board_no) {
        return mapper.findByBoardNo(board_no);
    }

    public void insert(Comment comment) {
        mapper.insert(comment);
    }

    public Comment findById(Long comment_id) {
        return mapper.findById(comment_id);
    }

    public void delete(Long comment_id) {
        mapper.delete(comment_id);
    }

    // 댓글 수정 (이거 하나만 쓰면 됨)
    public void updateComment(Long commentId, String content) {

        Comment comment = new Comment();
        comment.setComment_id(commentId);
        comment.setContent(content);

        mapper.update(comment);
    }
}