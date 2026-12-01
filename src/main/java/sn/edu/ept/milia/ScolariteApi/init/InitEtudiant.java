package sn.edu.ept.milia.ScolariteApi.init;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class InitEtudiant implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initialisation des etudiants");
        Etudiant e1=new Etudiant();
        e1.setId(1);
        e1.setPrenom("Abdou");
        e1.setNom("Ba");
        e1.setAdresse("Thies");
        e1.setDateNaissance(LocalDate.of(2000, 12, 21));
        e1.setDateModification(LocalDateTime.now());
        etudiantRepository.save(e1);
        System.out.println("Enregistrement ok étudiant ");
    }
}
