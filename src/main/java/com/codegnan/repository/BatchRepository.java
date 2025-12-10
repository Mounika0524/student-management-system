package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.model.Batch;

public interface BatchRepository extends JpaRepository<Batch, Long> {
	
}