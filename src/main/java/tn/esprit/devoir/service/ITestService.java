package tn.esprit.devoir.service;

import tn.esprit.devoir.entite.Client;
import tn.esprit.devoir.entite.Cuisinier;
import tn.esprit.devoir.entite.Plat;

import java.util.List;

public interface ITestService {
    public Client ajouterClient(Client client);
    public void ajouterCuisinier (Cuisinier cuisinier);
    public void ajouterPlatAffecterClientEtCuisinier (Plat plat, Integer idClient, Integer idCuisinier);
    List<Plat> AfficherListePlatsParClient (String nom, String prenom);
    public float MontantApayerParClient(Integer idClient);
    public void ModifierImc(Integer idclient);
    public void AfficherListeCuisinier();


}
