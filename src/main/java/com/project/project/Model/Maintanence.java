package com.project.project.Model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Maintanence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    
    private String maintenanceType; 

    private String description;     

    private LocalDate date;

    private Double cost;

    private String responsiblePerson;

   public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getMaintenanceType() {
         return maintenanceType; 
        }

    public void setMaintenanceType(String maintenanceType) {
         this.maintenanceType = maintenanceType; 
        }

    public String getDescription() {
         return description;
         }

    public void setDescription(String description) {
         this.description = description; 
        }

    public LocalDate getDate() {
         return date; 
        }

    public void setDate(LocalDate date) {
         this.date = date; 
        }

    public Double getCost() {
         return cost; 
        }

    public void setCost(Double cost) {
         this.cost = cost; }


    public String getResponsiblePerson() {
         return responsiblePerson; 
        }

    public void setResponsiblePerson(String responsiblePerson) { 
        this.responsiblePerson = responsiblePerson; 
    }
}
