package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.iPhone;
@Repository
public interface iPhonerepository extends JpaRepository<iPhone, Integer> {

}
