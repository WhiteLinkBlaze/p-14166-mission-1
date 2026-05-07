package com.back;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class BackApplicationTests {
    @Autowired
    private QuestionRepository questionRepository;

    @BeforeEach
    @DisplayName("초기 세팅")
    void contextLoads() {
        Question q1 = new Question();
        q1.setSubject("sbb가 무엇인가요?");
        q1.setContent("sbb에 대해서 알고 싶습니다.");
        this.questionRepository.save(q1);  // 첫번째 질문 저장

        Question q2 = new Question();
        q2.setSubject("스프링부트 모델 질문입니다.");
        q2.setContent("id는 자동으로 생성되나요?");
        this.questionRepository.save(q2);  // 두번째 질문 저장
    }
    @Test
    @DisplayName("findAll")
    void findAllTest(){
        List<Question> all = this.questionRepository.findAll();
        assertEquals(2,all.size());

        Question q = all.getFirst();
        assertEquals("sbb가 무엇인가요?", q.getSubject());
    }
    @Test
    @DisplayName("findById")
    void findByIdTest(){
        Optional<Question> opQ = this.questionRepository.findById(1);
        assertEquals(false, opQ.isEmpty());
        Question q = opQ.get();
        assertEquals("sbb가 무엇인가요?",q.getSubject());
    }

}
