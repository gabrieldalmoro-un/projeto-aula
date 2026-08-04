package com.clickcounter.repository;

import com.clickcounter.model.Counter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CounterRepository extends JpaRepository<Counter, Long> {
    Counter findByIdOrElseCreate();
}
