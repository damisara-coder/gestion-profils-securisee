package ma.fstt.gestionprofils.services;

import ma.fstt.gestionprofils.entities.Droit;
import java.util.List;

public interface DroitService {
    Droit createDroit(Droit droit);
    Droit updateDroit(Long id, Droit droit);
    void deleteDroit(Long id);
    Droit getDroitById(Long id);
    List<Droit> getAllDroits();
}