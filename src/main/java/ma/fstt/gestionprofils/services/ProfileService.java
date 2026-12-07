package ma.fstt.gestionprofils.services;

import ma.fstt.gestionprofils.entities.Profile;
import java.util.List;

public interface ProfileService {
    Profile createProfile(Profile profile);
    Profile updateProfile(Long id, Profile profile);
    void deleteProfile(Long id);
    Profile getProfileById(Long id);
    List<Profile> getAllProfiles();
    Profile assignDroitToProfile(Long profileId, Long droitId);
    Profile removeDroitFromProfile(Long profileId, Long droitId);
}