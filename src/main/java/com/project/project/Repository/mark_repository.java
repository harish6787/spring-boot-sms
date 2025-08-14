package com.project.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.project.Model.mark;

import java.util.List;

public interface mark_repository extends JpaRepository<mark,Long>{
    List<mark> findByTotalLessThan(int total);

}
