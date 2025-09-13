package com.altynbekova.top.practice.testingservice.controller;

import com.altynbekova.top.practice.testingservice.dto.AnswersDto;
import com.altynbekova.top.practice.testingservice.entity.Test;
import com.altynbekova.top.practice.testingservice.exception.ServiceException;
import com.altynbekova.top.practice.testingservice.service.TestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.stream.Stream;

@Controller
@RequestMapping("tests")
public class TestController {
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping
    public String all(Model model) {
        model.addAttribute("tests", testService.findAll());
        return "test/all";
    }

    @GetMapping("/{id}")
    public String find(@PathVariable long id, Model model) throws ServiceException {
        Test test = testService.find(id);
        model.addAttribute("test", test);
        model.addAttribute("answersDto", new AnswersDto(Stream
                .generate(() -> Long.valueOf(-1))
                .limit(test.getQuestions().size())
                .toList()
        ));
        return "test/submit";
    }

    @PostMapping
    public String postWrapper(@ModelAttribute AnswersDto answersDto, Model model) {
        model.addAttribute("result", testService.getResult(answersDto.getIds()));
        return "test/result";

    }
}
