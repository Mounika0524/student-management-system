package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.model.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
	
}