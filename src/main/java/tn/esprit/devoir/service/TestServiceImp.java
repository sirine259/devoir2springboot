package tn.esprit.devoir.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.devoir.entite.Client;
import tn.esprit.devoir.entite.Cuisinier;
import tn.esprit.devoir.entite.Plat;
import tn.esprit.devoir.repository.ClientRepo;
import tn.esprit.devoir.repository.CuisinierRepo;
import tn.esprit.devoir.repository.PlatRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
@AllArgsConstructor
public class TestServiceImp implements ITestService{
    ClientRepo clientRepo;
    CuisinierRepo cuisinierRepo;
    PlatRepo platRepo;
    @Override
    public Client ajouterClient(Client client) {
        return clientRepo.save(client);
    }

    @Override
    public void ajouterCuisinier(Cuisinier cuisinier) {
        cuisinierRepo.save(cuisinier);
    }

    @Override
    @Transactional
    public void ajouterPlatAffecterClientEtCuisinier(Plat plat, Integer idClient, Integer idCuisinier) {
        Client cl=clientRepo.findById(idClient).orElse(null);
        Cuisinier cu=cuisinierRepo.findById(idCuisinier).orElse(null);
//        cl.getPlats().add(plat);
//        cu.getPlats().add(plat);
        plat.setClient(cl);
        plat.getCuisiniers().add(cu);
        platRepo.save(plat);

    }

    @Override
    public List<Plat> AfficherListePlatsParClient(String nom, String prenom) {
        List<Plat> ll=new ArrayList<>();
        Client cc=clientRepo.findByNomAndPrenom(nom,prenom);
        cc.toString();
        Set<Plat> tousplat=cc.getPlats();
        for (Plat pp:tousplat)
            ll.add(pp);

        return ll;
    }

    @Override
    public float MontantApayerParClient(Integer idClient) {
        float  total=0;
        Client ccc=clientRepo.findById(idClient).orElse(null);
        Set<Plat> liste= ccc.getPlats();

        for (Plat p:liste)
            total+=p.getPrix();

        if (total==0)
            total=120;
        return total;
    }


    @Override
    public void ModifierImc(Integer idclient) {
        int totalcalo=0;
        Client client =clientRepo.findById(idclient).orElse(null);
        Set<Plat> liste= client.getPlats();
        for (Plat p:liste)
        {totalcalo+=p.getCalories();}

        if (totalcalo<2000)
            client.setImc(Client.Imc.FAIBLE);
        if (totalcalo==2000)
            client.setImc(Client.Imc.IDEAL);
        if (totalcalo>2000)
            client.setImc(Client.Imc.FORT);

        clientRepo.save(client);
    }
    @Transactional
    @Scheduled(cron = "*/15 * * * * *")
    @Override
    public void AfficherListeCuisinier() {
        List<Cuisinier> l=cuisinierRepo.findAll();
        for (Cuisinier c:l)
        {
            Set<Plat> plats=c.getPlats();
            int s=0;
            for (Plat p:plats)
                if (p.getCategorie()== Plat.Categorie.PRINCIPAL)
                    s+=1;
            if (s>2)
                log.info("cuisiniers ayant préparé au minimum deux plats de catégorie Principal "+c.getNom());

            log.info("cuisiniers ayant préparé au minimum deux plats de catégorie Principal "+c.getNom());
        }

        //
    }



}
