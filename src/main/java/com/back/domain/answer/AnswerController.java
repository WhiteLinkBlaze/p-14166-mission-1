package com.back.domain.answer;

import com.back.domain.question.Question;
import com.back.domain.question.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/answer")
@Controller
@RequiredArgsConstructor
public class AnswerController {
    private final AnswerService answerService;
    private final QuestionService questionService;

    @PostMapping("/create/{question_id}")
    public String create(@PathVariable("question_id")Integer id,
                         @RequestParam(value="content") String content) {
        Question question = questionService.getQuestion(id);
        answerService.write(question,content);
        return String.format("redirect:/question/detail/AI/%d",id);
    }
}
