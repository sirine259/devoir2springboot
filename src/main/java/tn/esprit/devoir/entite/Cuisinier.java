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
public class Cuisinier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCuisinier;
    private String nom;
    private String prenom;


    @ManyToMany(fetch = FetchType.EAGER,mappedBy="cuisiniers", cascade = CascadeType.ALL)
    private Set<Plat> plats;


}
