package com.altynbekova.top.practice.testingservice.dto;

import com.altynbekova.top.practice.testingservice.entity.Answer;
import com.altynbekova.top.practice.testingservice.entity.Test;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class QuestionDto {
    private Long id;

    private String text;

    private AnswerDto answer;
}
