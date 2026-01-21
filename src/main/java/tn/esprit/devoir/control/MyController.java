package tn.esprit.devoir.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.devoir.entite.Client;
import tn.esprit.devoir.entite.Cuisinier;
import tn.esprit.devoir.entite.Plat;
import tn.esprit.devoir.service.ITestService;

import java.util.Date;
import java.util.List;

@RestController

@RequestMapping("/xxxxxxxxxxxxx")
public class MyController {
    @Autowired
    ITestService testService;

    @PostMapping("/add-client")
    public Client addChaeazembre(@RequestBody Client c) {

        return testService.ajouterClient(c);
    }

    @PostMapping("/add-cuisinier")
    public void addChmbre(@RequestBody Cuisinier c) {

         testService.ajouterCuisinier(c);
    }
    @PostMapping("/add-plattocuiandcli/{icl}/{icu}")
    public void addChzdaazeazdmbre(@RequestBody Plat c,@PathVariable("icl") Integer icl,@PathVariable("icu") Integer icu) {

         testService.ajouterPlatAffecterClientEtCuisinier(c,icl,icu);
    }

    @GetMapping("/retrieve-platclient/{n}/{p}")
    public List<Plat> getChameazebres(@PathVariable("n") String n,@PathVariable("p") String p) {
        return testService.AfficherListePlatsParClient(n,p);
    }

    @GetMapping("/totalprix/{id}")
    public float getChameazebres(@PathVariable("id") Integer p) {
        return testService.MontantApayerParClient(p);
    }


    @PostMapping("/clientimc/{id}")
    public void addChmbre(@PathVariable("id") Integer p) {

        testService.ModifierImc(p);
    }


//    @PostMapping("/add-evenement")
//    public Evenement addChaeazembre(@RequestBody Evenement c) {
//        Evenement chambre = evenementService.ajoutAffectEvenParticip(c);
//        return chambre;


//    @GetMapping("/retrieve-logistique/{dd}/{df}")
//    public List<Logistique> getChambres(@PathVariable("dd")@DateTimeFormat(pattern = "yyyy-MM-dd") Date dd, @PathVariable("df")@DateTimeFormat(pattern = "yyyy-MM-dd") Date df) {
//        return logistiqueService.getLogistiquesDates(dd,df);
//

//    @GetMapping("/retrieve-par")
//    public List<Participant> getChambres() {
//        return participantService.getParReservLogis();
//    }




}
