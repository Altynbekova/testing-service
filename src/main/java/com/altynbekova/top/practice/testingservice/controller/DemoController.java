package com.altynbekova.top.practice.testingservice.controller;

import com.altynbekova.top.practice.testingservice.dto.*;
import com.altynbekova.top.practice.testingservice.entity.Test;
import com.altynbekova.top.practice.testingservice.exception.ServiceException;
import com.altynbekova.top.practice.testingservice.service.TestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Controller
@RequestMapping("demo")
public class DemoController {
    private static List<Wrapper> wrappers = new ArrayList(List.of(
            Wrapper.builder()
                    .name("Wrapper1")
                    .contents(new ArrayList<>(List.of(
                            Content.builder()
                                    .text("Content1 of Wrapper1")
                                    .build(),
                            Content.builder()
                                    .text("Content2 of Wrapper1")
                                    .build()
                    ))).build(),
            Wrapper.builder()
                    .name("Wrapper2")
                    .contents(new ArrayList<>(List.of(
                            Content.builder()
                                    .text("Content1 of Wrapper2")
                                    .build(),
                            Content.builder()
                                    .text("Content2 of Wrapper2")
                                    .build()
                    ))).build()
    ));
    private final TestService testService;

    public DemoController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping
    public String getWrapper(Model model) throws ServiceException {
        Test test = testService.find(1);
        TestDto testDto = TestDto.builder()
                .title(test.getTitle())
                .questions(test.getQuestions().stream()
                        .map(q ->
                                QuestionDto.builder()
                                        .text(q.getText())
                                        .answer(new AnswerDto())
                                        .build())
                        .collect(Collectors.toList()))
                .build();
        model.addAttribute("test", test);
        model.addAttribute("testDto", testDto);
        model.addAttribute("answersDto", new AnswersDto(Stream
                .generate(() -> Long.valueOf(-1))
                .limit(testDto.getQuestions().size())
                .toList()));
        return "/demo/wrapper-post";

    }

    @PostMapping
    public String postWrapper(@ModelAttribute AnswersDto answersDto, Model model) {
        model.addAttribute("result", testService.getResult(answersDto.getIds()));
        return "/demo/post-result";

    }
}
