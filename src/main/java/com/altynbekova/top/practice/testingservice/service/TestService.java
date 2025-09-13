package com.altynbekova.top.practice.testingservice.service;

import com.altynbekova.top.practice.testingservice.entity.Test;
import com.altynbekova.top.practice.testingservice.exception.ServiceException;
import com.altynbekova.top.practice.testingservice.respository.AnswerRepository;
import com.altynbekova.top.practice.testingservice.respository.TestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestService {
    private final TestRepository testRepository;
    private final AnswerRepository answerRepository;

    public TestService(TestRepository testRepository, AnswerRepository answerRepository) {
        this.testRepository = testRepository;
        this.answerRepository = answerRepository;
    }

    public Test find(long id) throws ServiceException {
        return testRepository.findById(id).orElseThrow(() -> new ServiceException("Cannot find test by id=" + id));

    }

    public List<Test> findAll() {
        return testRepository.findAll();
    }

    public int getResult(List<Long> answersIds) {
//        return testRepository.getResult(answersIds);
        return answerRepository.countByCorrectIsTrueAndIdIn(answersIds);
    }
}
