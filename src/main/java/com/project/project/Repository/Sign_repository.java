package com.project.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.project.Model.Sign_model;



public interface Sign_repository extends JpaRepository<Sign_model,Long>{
    Sign_model  findByUsername(String username);
}
