package com.boot.board.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.boot.board.model.Book;

@Mapper
public interface BookMapper {

    // 전체 목록
    List<Book> findAll();

    // 상세 조회
    Book findById(@Param("bookId") Long id);

    // 등록
    void insert(Book book);

    // 수정
    void update(Book book);

    // 삭제
    void delete(Long id);

	List<Book> findByTitle(String keyword);
	
	List<Book> findByWriter(String writer);
}