package com.boot.board.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.boot.board.model.Member;

@Mapper
public interface MemberMapper {
    Member login(Member member);
}
