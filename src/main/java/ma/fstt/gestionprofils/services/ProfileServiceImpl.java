package ma.fstt.gestionprofils.services;

import ma.fstt.gestionprofils.entities.Droit;
import ma.fstt.gestionprofils.entities.Profile;
import ma.fstt.gestionprofils.repositories.DroitRepository;
import ma.fstt.gestionprofils.repositories.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private DroitRepository droitRepository;

    @Override
    public Profile createProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    @Override
    public Profile updateProfile(Long id, Profile details) {
        Profile profile = getProfileById(id);
        profile.setCode(details.getCode());
        profile.setLibelle(details.getLibelle());
        return profileRepository.save(profile);
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepository.deleteById(id);
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile introuvable : " + id));
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    @Override
    public Profile assignDroitToProfile(Long profileId, Long droitId) {
        Profile profile = getProfileById(profileId);
        Droit droit = droitRepository.findById(droitId)
                .orElseThrow(() -> new RuntimeException("Droit introuvable : " + droitId));
        profile.getDroits().add(droit);
        return profileRepository.save(profile);
    }

    @Override
    public Profile removeDroitFromProfile(Long profileId, Long droitId) {
        Profile profile = getProfileById(profileId);
        profile.getDroits().removeIf(d -> d.getId().equals(droitId));
        return profileRepository.save(profile);
    }
}