package com.project.project.Controller;

import com.project.project.Model.Fees;

import com.project.project.Repository.Fees_rep;

import org.springframework.ui.Model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.util.List;

@Controller
public class FeesController {

    @Autowired
    private Fees_rep feesrep;

    @GetMapping("/fees-collection")
    public String feesfun() {
        return "Fees_collection"; 
    }

    @PostMapping("/feesCollectionForm")
    public String fessfun2(
            @RequestParam String studentName,
            @RequestParam String rollNumber,
            @RequestParam Double feesAmount,
            @RequestParam LocalDate paymentDate) {
        
        Fees fees = new Fees();
        fees.setStudentName(studentName);
        fees.setRollNumber(rollNumber);
        fees.setFeesAmount(feesAmount);
        fees.setPaymentDate(paymentDate); 

        feesrep.save(fees);

        return "redirect:/fees-collection";
    }

    // @GetMapping("/fees_detail")
    // public String detailfun(Model model){
    //     List<Fees> list = feesrep.findAll();
    //     model.addAttribute("data",list);
    //     return "Fees_view";
    // }


    @GetMapping("/fees_detail")
public String viewBusDetails(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5") int size, Model model) {
     Pageable pageable = PageRequest.of(page, size, Sort.by("studentName").ascending());
    Page<Fees> data = feesrep.findAll(pageable); // 5 per page
    model.addAttribute("data", data.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", data.getTotalPages());
    return "Fees_view"; // your HTML file name
}

    @GetMapping("/fees_edi")
    public String edifun(@RequestParam Long pass,Model mod){
        Fees abi = feesrep.findById(pass).orElse(null);
        mod.addAttribute("data", abi);
        return "Fees_edit";
    }

    @PostMapping("/fees_update")
    public String updatefun(@RequestParam Long id,
            @RequestParam String studentName,
            @RequestParam String rollNumber,
            @RequestParam Double feesAmount,
            @RequestParam LocalDate paymentDate){
                Fees sofi = feesrep.findById(id).orElse(null);

                if(sofi != null){
                   sofi.setStudentName(studentName);
                   sofi.setRollNumber(rollNumber);
                   sofi.setFeesAmount(feesAmount);
                   sofi.setPaymentDate(paymentDate); 

                   feesrep.save(sofi); 
                }
                return "redirect:/fees_detail";
            }

            @GetMapping("/fees_del")
            public String delfun(@RequestParam Long remove){
                feesrep.deleteById(remove);
                return "redirect:/fees_detail";
            }

//             @GetMapping("/fees-unpaid")
// public String viewUnpaidFees(Model model) {
//     List<Fees> unpaidList = feesrep.findByFeesAmount(0.0); // or your logic
//     model.addAttribute("unpaidList", unpaidList);
//     return "fees_unpaid";
// }


@PostMapping("/delete-multiple-fees")
@ResponseBody
public ResponseEntity<String> deleteMultipleFees(@RequestBody List<Long> ids) {
    if (ids != null && !ids.isEmpty()) {
        feesrep.deleteAllById(ids);
        return ResponseEntity.ok("Deleted successfully");
    }
    return ResponseEntity.badRequest().body("No IDs provided");
}


}
