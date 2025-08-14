package com.project.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.project.project.Model.Fees;

public interface Fees_rep extends JpaRepository<Fees,Long>{
//  List<Fees> findByFeesAmount(Double amount);
   
}
