package com.project.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import com.project.project.Model.Institution;
import com.project.project.Repository.Institution_repository;
import org.springframework.ui.Model;



@Controller
public class Institution_controller {
    @Autowired
    private Institution_repository instrep;

    @GetMapping("/institution")
    public String instfun(){
        return "institution";
    }

    @PostMapping("/institutionForm")
    public String formfun(@RequestParam String  institutionName,
    @RequestParam String institutionCode,
    @RequestParam String institutionAddress,
    @RequestParam String  contactEmail,
    @RequestParam String contactPhone){
        Institution institution = new Institution();
        institution.setInstitutionName(institutionName);
        institution.setInstitutionCode(institutionCode);
        institution.setInstitutionAddress(institutionAddress);
        institution.setContactEmail(contactEmail);
        institution.setContactPhone(contactPhone);

        instrep.save(institution);

        return "redirect:/institution";
    }

    // @GetMapping("/institution_view")
    // public String viewfun(Model model){
    //  List<Institution> list = instrep.findAll(); 
    //  model.addAttribute("data", list);

    //  return "Institution_view";
    // }

        @GetMapping("/institution_view")
public String viewBusDetails(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "5") int size, Model model) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("institutionName").ascending());
    Page<Institution> data = instrep.findAll(pageable); // 5 per page
    model.addAttribute("data", data.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", data.getTotalPages());
    return "Institution_view"; // your HTML file name
}

    @GetMapping("/institution_edi")
    public String edifun(@RequestParam Long pass,Model mod){
        Institution nancy=instrep.findById(pass).orElse(null);
        mod.addAttribute("data", nancy);
        return "Institution_edit";
    }

    @PostMapping("/institution_update")
    public String updatefun(@RequestParam Long id,
    @RequestParam String institutionName,
    @RequestParam String institutionCode,
    @RequestParam String institutionAddress,
    @RequestParam String  contactEmail,
    @RequestParam String contactPhone){
        Institution abi = instrep.findById(id).orElse(null);

        if(abi != null){
        abi.setInstitutionName(institutionName);
        abi.setInstitutionCode(institutionCode);
        abi.setInstitutionAddress(institutionAddress);
        abi.setContactEmail(contactEmail);
        abi.setContactPhone(contactPhone);

        instrep.save(abi);    
        }
        return "redirect:/institution_view";
    }

    @GetMapping("/institution_del")
    public String delfun(@RequestParam Long remove){
        instrep.deleteById(remove);
        return "redirect:/institution_view";
    }

    @PostMapping("/delete-multiple-institutions")
@ResponseBody
public ResponseEntity<String> deleteMultipleInstitutions(@RequestBody List<Long> ids) {
    if (ids == null || ids.isEmpty()) {
        return ResponseEntity.badRequest().body("No IDs provided");
    }
    instrep.deleteAllById(ids);
    return ResponseEntity.ok("Deleted successfully");
}

}
