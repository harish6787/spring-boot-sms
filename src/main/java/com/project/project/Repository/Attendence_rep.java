package com.project.project.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.project.project.Model.Attendence;

public interface Attendence_rep extends JpaRepository<Attendence, Long> {

    @Query("SELECT a.studentName, a.rollNumber, COUNT(a) AS totalDays, " +
           "SUM(CASE WHEN a.attendance = 'Present' THEN 1 ELSE 0 END) AS presentDays " +
           "FROM Attendence a GROUP BY a.studentName, a.rollNumber")
    List<Object[]> findAttendanceSummary();  // ✅ Method needed by your controller
}
