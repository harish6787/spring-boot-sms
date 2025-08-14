// package com.project.project.Controller;

// import java.util.ArrayList;
// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import com.project.project.Model.StudentSummary; // ✅ Make sure this import matches the new class name

// import org.springframework.web.bind.annotation.GetMapping;


// import com.project.project.Repository.Attendence_rep;

// @Controller
// public class LowAttendanceController {

//     @Autowired
//     private Attendence_rep adminrep;

//     @GetMapping("/low-attendance")
//     public String showLowAttendance(Model model) {
//         List<Object[]> stats = adminrep.findAttendanceSummary();
//         List<StudentSummary> lowList = new ArrayList<>();

//         for (Object[] row : stats) {
//             String studentName = (String) row[0];
//             String rollNumber = (String) row[1];
//             long total = (long) row[2];
//             long present = (long) row[3];
//             double percentage = (present * 100.0) / total;

//             if (percentage < 75.0) {
//                 lowList.add(new StudentSummary(studentName, rollNumber, percentage));
//             }
//         }

//         model.addAttribute("lowAttendanceList", lowList);
//         return "low_attendance";
//     }
// }
