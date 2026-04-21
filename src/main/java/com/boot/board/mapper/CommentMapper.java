package com.boot.board.mapper;

import com.boot.board.model.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentMapper {

    List<Comment> findByBoardNo(Long board_no);
    void insert(Comment comment);
    Comment findById(Long comment_id);
    void delete(Long comment_id);
	void update(Comment comment);
	void updateComment(@Param("commentId") Long commentId,
            @Param("content") String content);
}