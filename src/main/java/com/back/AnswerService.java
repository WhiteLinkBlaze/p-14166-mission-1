package com.back;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnswerService {
    private final AnswerRepository answerRepository;

    Answer write(Question q, String content) {
        Answer ans = new Answer(q,content);
        this.answerRepository.save(ans);
        return ans;
    }

    Optional<Answer> findById(int id){
        return answerRepository.findById(id);
    }
}
