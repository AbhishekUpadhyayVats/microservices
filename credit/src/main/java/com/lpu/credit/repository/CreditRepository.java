package com.lpu.credit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.credit.entity.Credit;

public interface CreditRepository extends JpaRepository<Credit,Integer>{

}
