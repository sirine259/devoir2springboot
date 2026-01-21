package tn.esprit.devoir.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.devoir.entite.Client;

public interface ClientRepo extends JpaRepository<Client, Integer> {
    Client findByNomAndPrenom(String a,String b);
}
