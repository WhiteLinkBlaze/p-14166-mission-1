package com.back.domain.answer;

import ch.qos.logback.core.model.Model;
import com.back.domain.question.Question;
import com.back.domain.question.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/answer")
@Controller
@RequiredArgsConstructor
public class AnswerController {
    private final AnswerService answerService;
    private final QuestionService questionService;

    @PostMapping("/create/{question_id}")
    public String create(Model model,
                         @PathVariable("question_id")Integer id,
                         @RequestParam(value="content") String content) {
        Question question = questionService.getQuestion(id);
        answerService.write(question,content);
        return String.format("redirect:/question/detail/AI/%d",id);
    }
}
