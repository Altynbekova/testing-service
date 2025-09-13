package com.altynbekova.top.practice.testingservice.dto;

import com.altynbekova.top.practice.testingservice.entity.Question;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class TestDto {
    private Long id;

    private String title;
    private List<QuestionDto> questions;
}
