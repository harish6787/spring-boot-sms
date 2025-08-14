package com.project.project.Controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import com.project.project.Model.Attendence;
import com.project.project.Model.StudentSummary;
import com.project.project.Repository.Attendence_rep;



@Controller
public class Attendence_controller {

    @Autowired
    private Attendence_rep adminrep;

    @GetMapping("/student-attendance")
    public String mainfun(){
        return "student_attendence";
    }

    @PostMapping("/attendanceForm")
    public String formfun(@RequestParam String studentName,
    @RequestParam String rollNumber,
    @RequestParam String attendance,
    @RequestParam LocalDate attendanceDate){

        Attendence atten = new Attendence();
        atten.setStudentName(studentName);
        atten.setRollNumber(rollNumber);
        atten.setAttendance(attendance);
        atten.setAttendanceDate(attendanceDate);

        adminrep.save(atten);
        return "redirect:/student-attendance";
    }

// @GetMapping("/attendence_view")
// public String viewAttendance(Model model) {
//     List<Attendence> attendenceList = adminrep.findAll();
     
//     model.addAttribute("attendanceList", attendenceList);
//     return "Attendence_view";
// }



@GetMapping("/attendence_view")
public String viewAdmissions(Model model,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5") int size) {
                                 Pageable pageable = PageRequest.of(page, size, Sort.by("studentName").ascending());
    Page<Attendence> attenPage = adminrep.findAll(pageable);
    model.addAttribute("attendanceList", attenPage.getContent()); // ✅ Change here
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", attenPage.getTotalPages());
    return "Attendence_view";
}



    @GetMapping("/attendence_edi")
    public String edifun(@RequestParam Long pass,Model mod){
        Attendence abi = adminrep.findById(pass).orElse(null);
        mod.addAttribute("data", abi);
        return "Attendence_edit";
    }

    @PostMapping("/attendence_update")
    public String updatefun(@RequestParam Long id,
    @RequestParam String studentName,
    @RequestParam String rollNumber,
    @RequestParam String attendance,
    @RequestParam LocalDate attendanceDate){

        Attendence sofi = adminrep.findById(id).orElse(null);
        if(sofi != null){
        sofi.setStudentName(studentName);
        sofi.setRollNumber(rollNumber);
        sofi.setAttendance(attendance);
        sofi.setAttendanceDate(attendanceDate);

        adminrep.save(sofi);  
        }
        return "redirect:/attendence_view";
    }

    @GetMapping("/attendence_del")
    public  String delfun(@RequestParam Long remove){
        adminrep.deleteById(remove);
        return "redirect:/attendence_view";
    }

// attendence calculation

    @GetMapping("/low-attendance")
    public String showLowAttendance(Model model) {
        List<Object[]> stats = adminrep.findAttendanceSummary();
        List<StudentSummary> lowList = new ArrayList<>();

        for (Object[] row : stats) {
            String studentName = (String) row[0];
            String rollNumber = (String) row[1];
            long total = (long) row[2];
            long present = (long) row[3];
            double percentage = (present * 100.0) / total;

            if (percentage < 75.0) {
                lowList.add(new StudentSummary(studentName, rollNumber, percentage));
            }
        }

        model.addAttribute("lowAttendanceList", lowList);
        return "low_attendance";
    }


    @PostMapping("/delete-multiple-attendance")
@ResponseBody
public ResponseEntity<String> deleteMultiple(@RequestBody List<Long> ids) {
    if (ids != null && !ids.isEmpty()) {
        adminrep.deleteAllById(ids);
        return ResponseEntity.ok("Deleted");
    } else {
        return ResponseEntity.badRequest().body("No IDs provided");
    }
}

}
