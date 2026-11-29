package com.example.autoloc.controllers;
import com.example.autoloc.entities.Employe;
import com.example.autoloc.services.IEmployeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@AllArgsConstructor
@RequestMapping("/employe")
public class EmployeController {
    private final IEmployeService employeService;
    @PostMapping
    public Employe ajouterEmploye(@RequestBody Employe employe) {
        return employeService.ajouterEmploye(employe);
    }
    @PutMapping
    public Employe modifierEmploye(@RequestBody Employe employe) {
        return employeService.modifierEmploye(employe);
    }
    @GetMapping
    public List<Employe> getall() {
        return employeService.consulterEmployes();
    }
    @GetMapping("/getById/{idEmploye}")
    public Employe getEmployeById(@PathVariable Long idEmploye) {
        return employeService.consulterEmploye(idEmploye);
    }
    @DeleteMapping("/delete/{idEmploye}")
    public void deleteEmploye(@PathVariable Long idEmploye) {
        employeService.supprimerEmploye(idEmploye);
    }
    @PutMapping("/desaffecter/{idEmploye}")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }

    @PutMapping("/affecter/{idEmploye}/{idAgence}")
    public Employe affecterEmploye(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {

        return employeService.affecterEmploye(idEmploye, idAgence);
    }
}
