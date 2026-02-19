package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Android_user;
@Repository
public interface Android_userrepository extends JpaRepository<Android_user, Integer> {

}
