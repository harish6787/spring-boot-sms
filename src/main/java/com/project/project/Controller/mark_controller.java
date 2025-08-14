package com.project.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.error.Mark;
import org.springframework.ui.Model;

import com.project.project.Model.mark;


import com.project.project.Repository.mark_repository;



@Controller
public class mark_controller {

    @Autowired
    private mark_repository marrep;
    
   

    @GetMapping("/mark-processing")
    public String markfun(){
        return "Mark_processing";
    }
  @PostMapping("/markForm")
    public String submitMarks(@RequestParam String studentName,
                              @RequestParam String studentClass,
                              @RequestParam int tamil,
                              @RequestParam int english,
                              @RequestParam int math,
                              @RequestParam int science,
                              @RequestParam int social) {

        int total = tamil + english + math + science + social;
        double avg = total / 5.0;
        String grade = (avg >= 90) ? "A" :
                       (avg >= 75) ? "B" :
                       (avg >= 60) ? "C" :
                       (avg >= 40) ? "D" : "F";

        mark marks = new mark();
        marks.setStudentName(studentName);
        marks.setStudentClass(studentClass);
        marks.setTamil(tamil);
        marks.setEnglish(english);
        marks.setMath(math);
        marks.setScience(science);
        marks.setSocial(social);
        marks.setTotal(total);
        marks.setGrade(grade);

        marrep.save(marks);
        return "Mark_processing";
    }

    // @GetMapping("/markview")
    // public String viewfun(Model mod){
    //  List <mark>  list=marrep.findAll();
    //  mod.addAttribute("data",list);
    //  return "mark_view";
    // }

                    @GetMapping("/markview")
public String libdetail(@RequestParam(defaultValue = "0") int page,
                      @RequestParam(defaultValue = "5") int size, Model model) {
      Pageable pageable = PageRequest.of(page, size, Sort.by("studentName").ascending());
      Page<mark> data = marrep.findAll( pageable); // 5 per page
    model.addAttribute("data", data.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", data.getTotalPages());
    return "mark_view"; // your HTML file name
}

    @GetMapping("/edi_mark")
    public String editfun(@RequestParam Long pass,Model mod){
        mark sofi = marrep.findById(pass).orElse(null);
        mod.addAttribute("data",sofi);
        return "mark_edit";
    }

    @PostMapping("/Edit")
    public String edifun(@RequestParam Long id,@RequestParam String studentName,
    @RequestParam String studentClass,
    @RequestParam int tamil,
    @RequestParam int english,
    @RequestParam int math,
    @RequestParam int science,
    @RequestParam int social){
        int total = tamil + english + math + science + social;
        double avg = total / 5.0;

        String grade = (avg >= 90) ? "A" :
                       (avg >= 75) ? "B" :
                       (avg >= 60) ? "C" :
                       (avg >= 40) ? "D" : "F";
        mark abi = marrep.findById(id).orElse(null) ;
        if(abi != null){
            abi.setStudentName(studentName);
            abi.setStudentClass(studentClass);
            abi.setTamil(tamil);
            abi.setEnglish(english);
            abi.setMath(math);
            abi.setScience(science);
            abi.setSocial(social);
            abi.setTotal(total);
            abi.setGrade(grade);

            marrep.save(abi);
        }              
        return "redirect:/markview";
    }


    @GetMapping("/delete")
    public String delfun(@RequestParam Long remove){
        marrep.deleteById(remove);
        return "redirect:/markview";
    }


    @GetMapping("/fail-marks")
public String showFailedStudents(Model model) {
    List<mark> failedStudents = marrep.findByTotalLessThan(300); // assuming 300 is the passing total
    model.addAttribute("failedList", failedStudents);
    return "mark_fail";
}

@PostMapping("/mark_bulk_delete")
public String deleteMultipleMarks(@RequestParam("selectedIds") String selectedIds) {
    if (selectedIds != null && !selectedIds.isEmpty()) {
        String[] idsArray = selectedIds.split(",");
        for (String idStr : idsArray) {
            Long id = Long.parseLong(idStr);
            marrep.deleteById(id);
        }
    }
    return "redirect:/markview";
}


}
