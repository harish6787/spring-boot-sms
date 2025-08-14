package com.project.project.Controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.project.project.Model.book_fees;
import com.project.project.Repository.book_repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;


import org.springframework.ui.Model;

@Controller
public class book_fees_controller {
   @Autowired
   private book_repository bookrep;
   
   @GetMapping("/book-fees-others")
   public String bookfun(){
    return "Book_fees";
   }

   @PostMapping("/feesForm")
   public String formfun(@RequestParam int studentId,
            @RequestParam String studentName,
            @RequestParam String className,
            @RequestParam BigDecimal bookFee,
            @RequestParam BigDecimal labFee,
            @RequestParam BigDecimal sportsFee,
            @RequestParam BigDecimal otherFee){
             BigDecimal total = bookFee.add(labFee).add(sportsFee).add(otherFee);

              book_fees nancy = new book_fees();
              nancy.setStudentId(studentId);
              nancy.setStudentName(studentName);
              nancy.setClassName(className);
              nancy.setBookFee(bookFee);
              nancy.setLabFee(labFee);
              nancy.setSportsFee(sportsFee);
              nancy.setOtherFee(otherFee);
              nancy.setTotal(total);

              bookrep.save(nancy);

              return "redirect:/book-fees-others";
            }

            // @GetMapping("/book_view")
            // public String viewfun(Model model){
            //     List<book_fees> list = bookrep.findAll();
            //     model.addAttribute("data",list);
            //     return "Book_view";
            // }


            @GetMapping("/book_view")
public String viewBookFees(@RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "5") int size,
                           Model model) {
                             Pageable pageable = PageRequest.of(page, size, Sort.by("studentName").ascending());
    Page<book_fees> feesPage = bookrep.findAll(pageable);
    model.addAttribute("data", feesPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", feesPage.getTotalPages());
    return "Book_view"; // your Thymeleaf HTML filename
}


           @GetMapping("/book_edi")
    public String edifun(@RequestParam Long pass, Model mod) {
    book_fees abi = bookrep.findById(pass).orElse(null);
    mod.addAttribute("data", abi);
    return "Book_edit";
    }

           @PostMapping("/book_update")
           public String updatefun(@RequestParam Long id,
            @RequestParam int studentId,
            @RequestParam String studentName,
            @RequestParam String className,
            @RequestParam BigDecimal bookFee,
            @RequestParam BigDecimal labFee,
            @RequestParam BigDecimal sportsFee,
            @RequestParam BigDecimal otherFee){
                      BigDecimal total = bookFee.add(labFee).add(sportsFee).add(otherFee);

                      book_fees abi2 = bookrep.findById(id).orElse(null);
                      if(abi2 != null){
                        abi2.setStudentId(studentId);
              abi2.setStudentName(studentName);
              abi2.setClassName(className);
              abi2.setBookFee(bookFee);
              abi2.setLabFee(labFee);
              abi2.setSportsFee(sportsFee);
              abi2.setOtherFee(otherFee);
              abi2.setTotal(total);

              bookrep.save(abi2);
                      }
                      return "redirect:/book_view";
            }

            @GetMapping("/book_delete")
            public String delfun(@RequestParam Long remove){
                bookrep.deleteById(remove);
                return "redirect:/book_view";
            }




@PostMapping("/book_payment")
public String payBookFee(@RequestParam Long id, @RequestParam BigDecimal amount) {
    Optional<book_fees> optionalFee = bookrep.findById(id);
    if (optionalFee.isPresent()) {
        book_fees fee = optionalFee.get();

        BigDecimal currentPaid = fee.getPaid(); // already BigDecimal
        BigDecimal total = fee.getTotal();      // also BigDecimal

        BigDecimal newPaid = currentPaid.add(amount);

        // Cap the paid amount to total if it exceeds
        if (newPaid.compareTo(total) > 0) {
            newPaid = total;
        }

        fee.setPaid(newPaid);
        bookrep.save(fee);
    }
    return "redirect:/book_view";
}



@GetMapping("/fees-unpaid")
public String viewUnpaidFees(Model model) {
    List<book_fees> allFees = bookrep.findAll();
    List<book_fees> unpaid = allFees.stream()
        .filter(f -> f.getTotal().subtract(f.getPaid()).compareTo(BigDecimal.ZERO) > 0)
        .collect(Collectors.toList());
    model.addAttribute("unpaidFeeList", unpaid);
    return "Unpaid_Fees"; // Thymeleaf template name
}

@PostMapping("/book-delete-multiple")
@ResponseBody
public ResponseEntity<String> deleteMultipleBookFees(@RequestBody List<Long> ids) {
    if (ids != null && !ids.isEmpty()) {
        bookrep.deleteAllById(ids);
        return ResponseEntity.ok("Deleted");
    } else {
        return ResponseEntity.badRequest().body("No IDs provided");
    }
}


}
