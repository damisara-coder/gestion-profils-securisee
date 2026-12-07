package ma.fstt.gestionprofils.services;

import ma.fstt.gestionprofils.entities.Droit;
import ma.fstt.gestionprofils.repositories.DroitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DroitServiceImpl implements DroitService {

    @Autowired
    private DroitRepository droitRepository;

    @Override
    public Droit createDroit(Droit droit) {
        return droitRepository.save(droit);
    }

    @Override
    public Droit updateDroit(Long id, Droit details) {
        Droit droit = getDroitById(id);
        droit.setCode(details.getCode());
        droit.setLibelle(details.getLibelle());
        return droitRepository.save(droit);
    }

    @Override
    public void deleteDroit(Long id) {
        droitRepository.deleteById(id);
    }

    @Override
    public Droit getDroitById(Long id) {
        return droitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Droit introuvable : " + id));
    }

    @Override
    public List<Droit> getAllDroits() {
        return droitRepository.findAll();
    }
}