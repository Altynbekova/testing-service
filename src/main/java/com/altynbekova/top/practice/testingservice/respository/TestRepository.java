package com.altynbekova.top.practice.testingservice.respository;

import com.altynbekova.top.practice.testingservice.entity.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TestRepository extends JpaRepository<Test, Long> {
//    @Query(value = "select count(*) from answers where id in ? and correct=true", nativeQuery = true)
    @Query(value = "select count(*) from Answer where id in :answersIds and correct=true")
    int getResult(List<Long> answersIds);
}
