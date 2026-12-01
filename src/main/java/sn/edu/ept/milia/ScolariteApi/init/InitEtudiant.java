package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Component
public class InitEtudiant implements CommandLineRunner {

    private final EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {

        long nbEtudiants=etudiantRepository.count();
        System.out.println("nbre etudiant en base "+nbEtudiants);

        if(nbEtudiants==0) {
            System.out.println("Initialisation des etudiants");
            Etudiant e1 = new Etudiant();
            e1.setPrenom("Abdou");
            e1.setNom("Ba");
            e1.setAdresse("Thies");
            e1.setGenre(Genre.MASCULIN);
            e1.setDateNaissance(LocalDate.of(2000, 12, 21));
            e1.setDateModification(LocalDateTime.now());
            etudiantRepository.save(e1);
            System.out.println("Enregistrement ok étudiant ");
        }
    }
}
