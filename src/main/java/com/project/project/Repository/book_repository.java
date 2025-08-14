package com.project.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.project.Model.book_fees;

public interface book_repository extends JpaRepository<book_fees,Long>{
    
}
