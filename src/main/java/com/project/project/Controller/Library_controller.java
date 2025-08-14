package com.project.project.Controller;

import java.time.LocalDate;

import org.apache.tomcat.jni.Library;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import com.project.project.Model.library;

import com.project.project.Repository.library_repository;
import org.springframework.ui.Model;




import java.util.List;

@Controller
public class Library_controller {
    @Autowired
    private library_repository librep;

    @GetMapping("/library-management")
    public String libfun(){ 
        return "Library";
    }

    @PostMapping("/libraryform")
    public String libfun2(@RequestParam String studentId,@RequestParam String bookTitle,
    @RequestParam String authorName,@RequestParam LocalDate issueDate,@RequestParam LocalDate returnDate){

        library book = new library();
        book.setStudentId(studentId);
        book.setBookTitle(bookTitle);
        book.setAuthorName(authorName);
        book.setIssueDate(issueDate);
        book.setReturnDate(returnDate);

        librep.save(book);

        return "Library";
    }

    // @GetMapping("/library_view")
    // public String viewfun(Model model){
    //     List<library> list = librep.findAll();
    //     model.addAttribute("data", list);
    //     return "Library_view";
    // }

            @GetMapping("/library_view")
public String libdetail(@RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "5") int size, Model model) {
     Pageable pageable = PageRequest.of(page, size, Sort.by("authorName").ascending());
      Page<library> data = librep.findAll(pageable); // 5 per page
    model.addAttribute("data", data.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", data.getTotalPages());
    return "Library_view"; // your HTML file name
}

    @GetMapping("/library_edi")
    public String edifun(@RequestParam Long pass,Model model){

        System.out.println("Recieved pass: " + pass);
        
        library sofi = librep.findById(pass).orElse(null);
        model.addAttribute("data", sofi);
        return "library_edit";
    }

    @PostMapping("/library_update")
    public String updatefun(@RequestParam Long id,@RequestParam String studentId,
    @RequestParam String bookTitle,@RequestParam String authorName,
    @RequestParam LocalDate issueDate,@RequestParam LocalDate returnDate){

        library sofi = librep.findById(id).orElse(null);
        if(sofi != null){
            sofi.setStudentId(studentId);
            sofi.setBookTitle(bookTitle);
            sofi.setAuthorName(authorName);
            sofi.setIssueDate(issueDate);
            sofi.setReturnDate(returnDate);

            librep.save(sofi);
        }
        return "redirect:/library_view";
    }

    @GetMapping("/library_delete")
    public String delfun(@RequestParam Long remove){
        librep.deleteById(remove);
        return "redirect:/library_view";
    }


    @PostMapping("/delete-multiple-library")
@ResponseBody
public ResponseEntity<String> deleteMultipleLibrary(@RequestBody List<Long> ids) {
    if (ids == null || ids.isEmpty()) {
        return ResponseEntity.badRequest().body("No IDs provided");
    }
    librep.deleteAllById(ids);
    return ResponseEntity.ok("Deleted successfully");
}

   
}
