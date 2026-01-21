package tn.esprit.devoir.entite;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idClient;
    private String nom;
    private String prenom;
    @Enumerated(EnumType.STRING)
    private Imc imc;

    @OneToMany(cascade = CascadeType.ALL, mappedBy="client")
    private Set<Plat> Plats;


    public enum Imc{
        FAIBLE,IDEAL,FORT
    }


}