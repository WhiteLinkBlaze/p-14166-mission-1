package com.back;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
public class AnswerTest {
    @Autowired
    private AnswerService answerService;

    @Test
    @DisplayName("Test Find By ID Answer")
    void testFindById() {
        Optional<Answer> oa = this.answerService.findById(1);
        assertTrue(oa.isPresent());
        Answer a = oa.get();
        assertEquals(1, a.getQuestion().getId());
    }
}
