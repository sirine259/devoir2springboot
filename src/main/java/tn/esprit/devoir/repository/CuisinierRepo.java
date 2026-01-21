package tn.esprit.devoir.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.devoir.entite.Cuisinier;

public interface CuisinierRepo extends JpaRepository<Cuisinier, Integer> {
}
