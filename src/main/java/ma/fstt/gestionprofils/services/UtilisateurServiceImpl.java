package ma.fstt.gestionprofils.services;

import ma.fstt.gestionprofils.entities.Utilisateur;
import ma.fstt.gestionprofils.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Utilisateur createUtilisateur(Utilisateur utilisateur) {
        // Cryptage obligatoire du mot de passe avec BCrypt
        utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        return utilisateurRepository.save(utilisateur);
    }

    @Override
    public Utilisateur updateUtilisateur(Long id, Utilisateur details) {
        Utilisateur existing = getUtilisateurById(id);
        existing.setUsername(details.getUsername());
        existing.setEmail(details.getEmail());
        existing.setEnabled(details.isEnabled());

        if (details.getPassword() != null && !details.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(details.getPassword()));
        }
        if (details.getProfile() != null) {
            existing.setProfile(details.getProfile());
        }
        if (details.getRoles() != null && !details.getRoles().isEmpty()) {
            existing.setRoles(details.getRoles());
        }
        return utilisateurRepository.save(existing);
    }

    @Override
    public void deleteUtilisateur(Long id) {
        utilisateurRepository.deleteById(id);
    }

    @Override
    public Utilisateur getUtilisateurById(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + id));
    }

    @Override
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }
}