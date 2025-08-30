package com.example.AppGestion25_Houda.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "etudiants")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code; // ta PK "code"

    @NotBlank
    @Size(min = 2, max = 120)
    private String nom;

    @Email
    @NotBlank
    @Column(unique = true)
    private String email; // <-- DOIT s'appeler "email"

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formation_id")
    private Formation formation;
}
