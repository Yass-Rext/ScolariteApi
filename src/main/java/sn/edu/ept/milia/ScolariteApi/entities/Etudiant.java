package sn.edu.ept.milia.ScolariteApi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Etudiant {
    @Schema(
            description = "identifiant de l'étudiant doit etre unique"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    private String prenom;

    private String adresse;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Schema(
            description = "Numero de telephone d'un étudiant ou de ces parents",
            example = "+221782445654"
    )
    private String telephone;

    @Column(unique = true)
    private String email;

    private String password;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private Boolean isSenegalais;

    @Override
    public String toString() {
        return "Etudiant{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", genre=" + genre +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", dateNaissance=" + dateNaissance +
                ", dateModification=" + dateModification +
                ", isSenegalais=" + isSenegalais +
                '}';
    }
}
