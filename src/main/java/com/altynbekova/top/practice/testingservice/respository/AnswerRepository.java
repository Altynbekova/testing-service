package com.altynbekova.top.practice.testingservice.respository;

import com.altynbekova.top.practice.testingservice.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    int countByCorrectIsTrueAndIdIn(List<Long> ids);
}
