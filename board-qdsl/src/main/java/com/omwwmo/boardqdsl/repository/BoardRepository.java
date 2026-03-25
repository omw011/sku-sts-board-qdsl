package com.omwwmo.boardqdsl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import com.omwwmo.boardqdsl.domain.Board;

@Repository
public interface BoardRepository extends JpaRepository<Board, Integer>, QuerydslPredicateExecutor<Board>{

}
