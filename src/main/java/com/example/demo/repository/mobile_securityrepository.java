package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.mobile_security;
@Repository
public interface mobile_securityrepository extends JpaRepository<mobile_security, Integer> {

}
