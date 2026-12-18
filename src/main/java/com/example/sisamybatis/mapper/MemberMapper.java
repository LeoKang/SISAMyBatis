package com.example.sisamybatis.mapper;

import com.example.sisamybatis.model.Member;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberMapper {
    List<Member> selectAll();
}
