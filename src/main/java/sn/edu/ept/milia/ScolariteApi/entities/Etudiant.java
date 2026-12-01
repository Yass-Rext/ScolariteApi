package sn.edu.ept.milia.ScolariteApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    private String prenom;

    private String adresse;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

}
