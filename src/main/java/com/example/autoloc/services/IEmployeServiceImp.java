
package com.example.autoloc.services;
import com.example.autoloc.entities.Agence;
import com.example.autoloc.entities.Employe;
import com.example.autoloc.repositories.EmployeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.autoloc.repositories.AgenceRepository;
@Service
@AllArgsConstructor
public class IEmployeServiceImp implements IEmployeService {
    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    @Override
    public Employe ajouterEmploye(Employe employe) {
        return employeRepository.save(employe);
    }
    @Override
    public Employe modifierEmploye(Employe employe) {
        return employeRepository.save(employe);
    }
    @Override
    public List<Employe> consulterEmployes() {
        return employeRepository.findAll();
    }
    @Override
    public Employe consulterEmploye(Long idEmploye) {
        return employeRepository.findById(idEmploye).orElse(null);
    }
    @Override
    public void supprimerEmploye(Long idEmploye) {
        employeRepository.deleteById(idEmploye);

    }
    // Désaffecter un employé de son agence actuelle
    @Override
    public Employe desaffecterEmploye(Long idEmploye) {

        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new RuntimeException("Employe introuvable"));

        employe.setAgence(null);

        return employeRepository.save(employe);
    }

    // Affecter un employé à une nouvelle agence
    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {

        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new RuntimeException("Employe introuvable"));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable"));

        employe.setAgence(agence);

        return employeRepository.save(employe);
    }
}
