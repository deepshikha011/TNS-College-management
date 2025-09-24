package com.example.College.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.College.entity.College;

public interface CollegeRepo extends JpaRepository<College,Long>{

}