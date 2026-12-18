package com.example.sisamybatis;

import com.example.sisamybatis.mapper.MemberMapper;
import com.example.sisamybatis.model.Member;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MyBatisApplication implements ApplicationRunner {
    private final MemberMapper memberMapper;


    @Override
    public void run(ApplicationArguments args) throws Exception {
//        log.info("{}", memberMapper.selectAll());
//        log.info("{}", memberMapper.selectById(2L));
//        log.info("{}", memberMapper.selectByEmail("MiyeongKong@hanbit.co.kr"));
//        log.info("{}", memberMapper.selectAllOrderByAgeAsc());
//        log.info("{}", memberMapper.selectAllOrderBy("name", "desc"));

        Member member = Member.builder()
                .name("정혁")
                .email("HyeokJung@hanbit.co.kr")
                .age(10)
                .build();
        log.info("{}", memberMapper.insert(member));
        log.info("{}", memberMapper.selectAll());
    }
}
