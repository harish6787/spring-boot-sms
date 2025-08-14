package com.project.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.project.Model.Maintanence;

import com.project.project.Repository.Maintanence_rep;


@Controller
public class maintanence_controller {

    @Autowired 
    private Maintanence_rep maintanence_rep;
    
    @GetMapping("/expense-cost")
    public String expensefun(){
        return "Maintanence";
    }

    @PostMapping("/maintenance")
    public String mainfun(@ModelAttribute Maintanence maintan){
        maintanence_rep.save(maintan);
        return "Maintanence";
    }

    // @GetMapping("/maintanence_view")
    // public String viewfun(Model model){
    //  List<Maintanence> list = maintanence_rep.findAll();
    //  model.addAttribute("data", list);
    //  return "/maintanence_view";
    // }

                @GetMapping("/maintanence_view")
public String libdetail(@RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "5") int size, Model model) {
      Pageable pageable = PageRequest.of(page, size, Sort.by("responsiblePerson").ascending());
      Page<Maintanence> data = maintanence_rep.findAll(pageable); // 5 per page
    model.addAttribute("data", data.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", data.getTotalPages());
    return "/maintanence_view"; // your HTML file name
}

    @GetMapping("/maintanence_del")
    public String delfun(@RequestParam Long remove){
        maintanence_rep.deleteById(remove);
        return "redirect:/maintanence_view";
    }

    @PostMapping("/maintanence_multi_delete")
public String deleteSelected(@RequestParam("selectedIds") String selectedIds) {
    if (selectedIds != null && !selectedIds.isEmpty()) {
        String[] ids = selectedIds.split(",");
        for (String idStr : ids) {
            Long id = Long.parseLong(idStr);
            maintanence_rep.deleteById(id);
        }
    }
    return "redirect:/maintanence_view";
}

}
