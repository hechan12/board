package com.boot.board.mapper;

import com.boot.board.model.Board;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface BoardMapper {

	List<Board> findAll();
    Board findById(Long board_no);
    void insert(Board board);
    void update(Board board);
    void delete(Long board_no);
    void increaseViewCount(Long board_no);
    
}