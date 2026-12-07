package ma.fstt.gestionprofils.security;

import ma.fstt.gestionprofils.entities.Droit;
import ma.fstt.gestionprofils.entities.Profile;
import ma.fstt.gestionprofils.entities.Role;
import ma.fstt.gestionprofils.entities.Utilisateur;
import ma.fstt.gestionprofils.repositories.DroitRepository;
import ma.fstt.gestionprofils.repositories.ProfileRepository;
import ma.fstt.gestionprofils.repositories.RoleRepository;
import ma.fstt.gestionprofils.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private RoleRepository roleRepository;
    @Autowired private DroitRepository droitRepository;
    @Autowired private ProfileRepository profileRepository;
    @Autowired private UtilisateurRepository utilisateurRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN")));
        roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_USER")));

        Droit fullDroit = droitRepository.findByCode("ALL_ACCESS")
                .orElseGet(() -> droitRepository.save(new Droit(null, "ALL_ACCESS", "Accès complet")));

        Profile adminProfile = profileRepository.findByCode("SUPER_ADMIN")
                .orElseGet(() -> {
                    Profile p = new Profile();
                    p.setCode("SUPER_ADMIN");
                    p.setLibelle("Super Administrateur");
                    p.setDroits(Set.of(fullDroit));
                    return profileRepository.save(p);
                });

        if (utilisateurRepository.findByUsername("admin").isEmpty()) {
            Utilisateur admin = new Utilisateur();
            admin.setUsername("admin");
            admin.setEmail("admin@fstt.ma");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEnabled(true);
            admin.setProfile(adminProfile);
            admin.setRoles(Set.of(adminRole));
            utilisateurRepository.save(admin);
        }
    }
}