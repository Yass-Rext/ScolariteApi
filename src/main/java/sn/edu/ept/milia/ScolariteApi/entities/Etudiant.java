package sn.edu.ept.milia.ScolariteApi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Etudiant {
    @Id
    private Integer id;

    private String nom;

    private String prenom;

    private String adresse;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

}
