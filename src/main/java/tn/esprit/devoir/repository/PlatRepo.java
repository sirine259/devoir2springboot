package tn.esprit.devoir.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.devoir.entite.Plat;

public interface PlatRepo extends JpaRepository<Plat, Integer> {
}
