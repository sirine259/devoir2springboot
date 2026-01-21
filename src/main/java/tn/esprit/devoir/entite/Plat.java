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
public class Plat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPlat;
    private String label;
    private float prix;
    private float calories;
    @Enumerated(EnumType.STRING)
    private Categorie categorie;

    @ManyToOne
    Client client;

    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Cuisinier> cuisiniers;
    public enum Categorie{
        ENTREE,PRINCIPAL,DESSERT
    }
}
