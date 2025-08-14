package com.project.project.Controller;

import com.project.project.Model.tc;
import com.project.project.Repository.tc_repository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

@Controller
public class Tc_controller {

    @Autowired
    private tc_repository tcrep;

    @GetMapping("/transfer-certificate")
    public String loadForm() {
        return "TC";
    }

    @PostMapping("/tcForm")
    public String saveTC(@RequestParam String tcNumber,
                         @RequestParam String admissionNumber,
                         @RequestParam String studentName,
                         @RequestParam String fatherName,
                         @RequestParam String motherName,
                         @RequestParam String nationality,
                         @RequestParam String religionCaste,
                         @RequestParam LocalDate dobFigure,
                         @RequestParam String dobWords,
                         @RequestParam String gender,
                         @RequestParam String aadhaarNumber,
                         @RequestParam LocalDate admissionDate,
                         @RequestParam String lastClass,
                         @RequestParam String medium,
                         @RequestParam String lastSchool,
                         @RequestParam String promotionEligible,
                         @RequestParam String reason,
                         @RequestParam String conduct,
                         @RequestParam LocalDate issueDate,
                         @RequestParam String remarks,
                         @RequestParam("studentImage") MultipartFile studentImage) throws IOException {

        tc TC = new tc();
        TC.setTcNumber(tcNumber);
        TC.setAdmissionNumber(admissionNumber);
        TC.setStudentName(studentName);
        TC.setFatherName(fatherName);
        TC.setMotherName(motherName);
        TC.setNationality(nationality);
        TC.setReligionCaste(religionCaste);
        TC.setDobFigure(dobFigure);
        TC.setDobWords(dobWords);
        TC.setGender(gender);
        TC.setAadhaarNumber(aadhaarNumber);
        TC.setAdmissionDate(admissionDate);
        TC.setLastClass(lastClass);
        TC.setMedium(medium);
        TC.setLastSchool(lastSchool);
        TC.setPromotionEligible(promotionEligible);
        TC.setReason(reason);
        TC.setConduct(conduct);
        TC.setIssueDate(issueDate);
        TC.setRemarks(remarks);

        if (studentImage != null && !studentImage.isEmpty()) {
            if (studentImage.getSize() > 1024 * 1024 * 2) { // 2 MB max
                throw new IllegalArgumentException("Image too large. Max size is 2MB.");
            }
            TC.setStudentImage(studentImage.getBytes());
        }

        tcrep.save(TC);
        return "redirect:/transfer-certificate";
    }

    @GetMapping("/Tc_view")
    public String listTCs(@RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "5") int size,
                          Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("studentName").ascending());
        Page<tc> data = tcrep.findAll(pageable);
        model.addAttribute("data", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        return "TC_view";
    }

    @GetMapping("/tc_edi")
    public String editTC(@RequestParam Long pass, Model model) {
        tc tcRecord = tcrep.findById(pass).orElse(null);
        model.addAttribute("data", tcRecord);
        return "TC_edit";
    }

  @PostMapping("/tc_update")
public String updateTC(@RequestParam("id") Long id,
                       @RequestParam String tcNumber,
                       @RequestParam String admissionNumber,
                       @RequestParam String studentName,
                       @RequestParam String fatherName,
                       @RequestParam String motherName,
                       @RequestParam String nationality,
                       @RequestParam String religionCaste,
                       @RequestParam LocalDate dobFigure,
                       @RequestParam String dobWords,
                       @RequestParam String gender,
                       @RequestParam String aadhaarNumber,
                       @RequestParam LocalDate admissionDate,
                       @RequestParam String lastClass,
                       @RequestParam String medium,
                       @RequestParam String lastSchool,
                       @RequestParam String promotionEligible,
                       @RequestParam String reason,
                       @RequestParam String conduct,
                       @RequestParam LocalDate issueDate,
                       @RequestParam String remarks,
                       @RequestParam("studentImage") MultipartFile studentImage) throws IOException {

    Optional<tc> optional = tcrep.findById(id);

    if (optional.isPresent()) {
        tc existing = optional.get();

        // Set updated values
        existing.setTcNumber(tcNumber);
        existing.setAdmissionNumber(admissionNumber);
        existing.setStudentName(studentName);
        existing.setFatherName(fatherName);
        existing.setMotherName(motherName);
        existing.setNationality(nationality);
        existing.setReligionCaste(religionCaste);
        existing.setDobFigure(dobFigure);
        existing.setDobWords(dobWords);
        existing.setGender(gender);
        existing.setAadhaarNumber(aadhaarNumber);
        existing.setAdmissionDate(admissionDate);
        existing.setLastClass(lastClass);
        existing.setMedium(medium);
        existing.setLastSchool(lastSchool);
        existing.setPromotionEligible(promotionEligible);
        existing.setReason(reason);
        existing.setConduct(conduct);
        existing.setIssueDate(issueDate);
        existing.setRemarks(remarks);

        // Handle image update
        if (studentImage != null && !studentImage.isEmpty()) {
            if (studentImage.getSize() > 1024 * 1024 * 2) {
                throw new IllegalArgumentException("Image too large. Max size is 2MB.");
            }
            existing.setStudentImage(studentImage.getBytes());
        }

        tcrep.save(existing);
    }

    return "redirect:/Tc_view";
}


    @GetMapping("/tc_del")
    public String deleteTC(@RequestParam Long remove) {
        tcrep.deleteById(remove);
        return "redirect:/Tc_view";
    }

    @GetMapping("/image/{id}")
    public void showImage(@PathVariable Long id, HttpServletResponse response) throws IOException {
        Optional<tc> optional = tcrep.findById(id);
        if (optional.isPresent() && optional.get().getStudentImage() != null) {
            response.setContentType("image/jpeg");
            response.getOutputStream().write(optional.get().getStudentImage());
            response.getOutputStream().close();
        }
    }

@GetMapping("/print_tc")
public String forwardToPrintPage(@RequestParam("id") Long id, Model model) {
    Optional<tc> optional = tcrep.findById(id);
    if (optional.isPresent()) {
        model.addAttribute("tc", optional.get());
    } else {
        model.addAttribute("tc", null); // Still add to avoid Thymeleaf crash
    }
    return "tc_print";
}




@PostMapping("/tc_bulk_delete")
public String bulkDelete(@RequestParam("selectedIds") String selectedIds) {
    if (selectedIds != null && !selectedIds.isEmpty()) {
        String[] ids = selectedIds.split(",");
        for (String idStr : ids) {
            Long id = Long.parseLong(idStr);
            tcrep.deleteById(id);  // assuming tcRepository is your JPA repo
        }
    }
    return "redirect:/Tc_view";
}



}
