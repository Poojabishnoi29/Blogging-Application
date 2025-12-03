package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.post;

public interface Postrepo extends JpaRepository<post, Integer> {
	
}
