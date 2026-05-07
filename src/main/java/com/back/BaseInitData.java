package com.back;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {
    @Autowired
    @Lazy
    private BaseInitData self;
    private final QuestionService questionService;


    @Bean
    ApplicationRunner BaseInit() {
        return args -> {
            work1();
        };
    }

    void work1(){
        questionService.write("sbb가 무엇인가요?","sbb에 대해서 알고 싶습니다.");
        questionService.write("스프링부트 모델 질문입니다.","id는 자동으로 생성되나요?");  // 두번째 질문 저장
    }
}
