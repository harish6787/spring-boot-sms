package com.project.project.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.project.Model.bus;

import com.project.project.Repository.bus_repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@Controller
public class BusController {

    @Autowired
    private bus_repository bus_repository;

    @GetMapping("/transportation")
    public String transfun(){
        return "Bus_Route";
    }

    @PostMapping("/transportationForm")
    public String saveBus(@RequestParam int busNumber,@RequestParam String routeName,
    @RequestParam String driverName,@RequestParam String pickupLocation,@RequestParam String dropoffLocation) {

        bus nancy = new bus();
        nancy.setBusNumber(busNumber);
        nancy.setRouteName(routeName);
        nancy.setDriverName(driverName);
        nancy.setPickupLocation(pickupLocation);
        nancy.setDropoffLocation(dropoffLocation);
        bus_repository.save(nancy);
        return "redirect:/transportation";
    }

//    @GetMapping("/bus_detail")
// public String viewBus(Model model) {
//     List<bus> allBuses = bus_repository.findAll();
//     model.addAttribute("data", allBuses); 
//     return "Bus_view";
// }


@GetMapping("/bus_detail")
public String viewBusDetails(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5")int size, Model model) {
     Pageable pageable = PageRequest.of(page, size, Sort.by("driverName").ascending());
    Page<bus> data = bus_repository.findAll( pageable); // 5 per page
    model.addAttribute("data", data.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", data.getTotalPages());
    return "Bus_view"; // your HTML file name
}



  @GetMapping("/bus_edi")
    public String editfun(@RequestParam Long pass,Model mod){
        bus sofi = bus_repository.findById(pass).orElse(null);
        mod.addAttribute("data",sofi);
        return "Bus_edit";
    }



    @PostMapping("/bus_update")
    public String updateBus(@RequestParam Long id, @RequestParam int busNumber,@RequestParam String routeName,
    @RequestParam String driverName,@RequestParam String pickupLocation,@RequestParam String dropoffLocation) {

        bus nancy1 = bus_repository.findById(id).orElse(null);
        if(nancy1 != null){
              nancy1.setBusNumber(busNumber);
              nancy1.setRouteName(routeName);
              nancy1.setDriverName(driverName);
              nancy1.setPickupLocation(pickupLocation);
              nancy1.setDropoffLocation(dropoffLocation);

              bus_repository.save(nancy1);
        }
        
        return "redirect:/bus_detail";
    }

    @GetMapping("/delete_bus")
    public String deleteBus(@RequestParam Long remove) {
        bus_repository.deleteById(remove);
        return "redirect:/bus_detail";
    }

    @PostMapping("/delete-multiple-bus")
@ResponseBody
public ResponseEntity<String> deleteMultipleBuses(@RequestBody List<Long> ids) {
    if (ids != null && !ids.isEmpty()) {
        bus_repository.deleteAllById(ids);
        return ResponseEntity.ok("Deleted successfully");
    }
    return ResponseEntity.badRequest().body("No IDs provided");
}

}
