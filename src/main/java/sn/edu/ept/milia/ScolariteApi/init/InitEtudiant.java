package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@Slf4j
@Profile({"dev", "test"})
@Order(4)
@Component
@RequiredArgsConstructor
public class InitEtudiant implements CommandLineRunner {

    private static final String DOMAIN = "@ept.edu.sn";
    private static final String PASSWORD_CHARS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int PASSWORD_LENGTH = 5;

    private final EtudiantRepository etudiantRepository;
    private final Set<String> emailsUtilises = new HashSet<>();
    @Value("${scolarite.generation.nb-etudiants}")
    private Integer nbEtudiantsToCreate;

    @Value("${scolarite.generation.taux-homme}")
    private double tauxHomme;

    @Value("${scolarite.generation.taux-senegalais}")
    private double tauxSenegalais;

    private final Random random = new Random();

    @Override
    public void run(String... args) throws Exception {
        log.debug("Debut d'initialisation des etudiants");


        long nbEtudiants = etudiantRepository.count();
        log.info("Le nombre d'étudiants en base est : {}", nbEtudiants);
        if(nbEtudiants==0) {
            log.warn("Pas d'étudiants en base de données");
            log.warn("Debut de creation automatique de {} etudiants", nbEtudiantsToCreate);

            for (int i = 0; i < nbEtudiantsToCreate; i++) {
                Etudiant e = generateEtudiant();
                etudiantRepository.save(e);
            }
        }
        else{
            log.warn("Il existe deja des etudiants en base, pas d'initialisation");
            }

        }

    private Etudiant generateEtudiant() {
        log.debug("Creation aleatoire d'un etudiant");
        Etudiant e = new Etudiant();
        String[] nomsTab;
        String [] prenomsTab;
        Genre genre;

        if(Math.random()<tauxSenegalais) {
            log.debug("Un senegalais sera créer");
            e.setIsSenegalais(true);
            nomsTab = DataGenUtils.NOMS_SN;

            if (Math.random() < tauxHomme) {
                prenomsTab = DataGenUtils.PRENOMS_H_SN;
                genre = Genre.MASCULIN;
                log.debug("un homme sera crée");
            } else {
                log.debug("Une femme sera crée");
                prenomsTab = DataGenUtils.PRENOMS_F_SN;
                genre = Genre.FEMININ;
            }

        }
        else{
            log.debug("Un etranger sera creer");
            e.setIsSenegalais(false);
            nomsTab = DataGenUtils.NOMS_AFR;
            if (Math.random()<tauxHomme){
                prenomsTab = DataGenUtils.PRENOMS_H_AFR;
                genre = Genre.MASCULIN;
                log.debug("un homme sera crée");
            }
            else{
                prenomsTab = DataGenUtils.PRENOMS_F_AFR;
                genre = Genre.FEMININ;
                log.debug("un femme sera crée");

            }

            }
        e.setPrenom(randomValue(prenomsTab));
        e.setNom(randomValue(nomsTab));
        e.setGenre(genre);
        e.setEmail(generateEmail(e.getPrenom(), e.getNom()));
        e.setPassword(generatePassword());
        e.setDateNaissance(randomDateNaissance());
        e.setDateModification(LocalDateTime.now());
        return e;
    }

    private String generateEmail(String prenom, String nom) {
        String base = normaliser(prenom.substring(0, 1) + nom);
        String email = base + DOMAIN;

        int suffixe = 1;
        while (emailsUtilises.contains(email) || etudiantRepository.existsByEmail(email)) {
            email = base + suffixe + DOMAIN;
            suffixe++;
        }
        emailsUtilises.add(email);
        return email;
    }

    private String generatePassword() {
        StringBuilder sb = new StringBuilder(PASSWORD_LENGTH);
        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            sb.append(PASSWORD_CHARS.charAt(random.nextInt(PASSWORD_CHARS.length())));
        }
        return sb.toString();
    }

    private static String normaliser(String valeur) {
        return Normalizer.normalize(valeur, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("[^a-zA-Z0-9]", "")
                .toLowerCase();
    }

    private LocalDate randomDateNaissance() {
        LocalDate aujourdHui = LocalDate.now();
        LocalDate lePlusAge = aujourdHui.minusYears(35);
        LocalDate lePlusJeune = aujourdHui.minusYears(22);
        long nbJours = ChronoUnit.DAYS.between(lePlusAge, lePlusJeune);
        return lePlusAge.plusDays(random.nextLong(nbJours + 1));
    }

    private String randomValue(String[] tab){
        int pos = random.nextInt(tab.length);
        return tab[pos];
    }
}

