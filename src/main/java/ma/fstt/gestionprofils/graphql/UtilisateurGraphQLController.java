package ma.fstt.gestionprofils.graphql;

import ma.fstt.gestionprofils.entities.Role;
import ma.fstt.gestionprofils.entities.Utilisateur;
import ma.fstt.gestionprofils.repositories.ProfileRepository;
import ma.fstt.gestionprofils.repositories.RoleRepository;
import ma.fstt.gestionprofils.services.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
public class UtilisateurGraphQLController {

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private RoleRepository roleRepository;

    @QueryMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<Utilisateur> allUtilisateurs() {
        return utilisateurService.getAllUtilisateurs();
    }

    @QueryMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public Utilisateur utilisateurById(@Argument Long id) {
        return utilisateurService.getUtilisateurById(id);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Utilisateur createUtilisateur(@Argument UtilisateurInput input) {
        Utilisateur u = mapInputToUtilisateur(input);
        return utilisateurService.createUtilisateur(u);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Utilisateur updateUtilisateur(@Argument Long id, @Argument UtilisateurInput input) {
        Utilisateur u = mapInputToUtilisateur(input);
        return utilisateurService.updateUtilisateur(id, u);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Boolean deleteUtilisateur(@Argument Long id) {
        utilisateurService.deleteUtilisateur(id);
        return true;
    }

    private Utilisateur mapInputToUtilisateur(UtilisateurInput input) {
        Utilisateur u = new Utilisateur();
        u.setUsername(input.getUsername());
        u.setEmail(input.getEmail());
        u.setPassword(input.getPassword());
        u.setEnabled(input.getEnabled() != null ? input.getEnabled() : true);

        if (input.getProfileId() != null) {
            u.setProfile(profileRepository.findById(input.getProfileId()).orElse(null));
        }
        if (input.getRoleIds() != null && !input.getRoleIds().isEmpty()) {
            Set<Role> roles = new HashSet<>(roleRepository.findAllById(input.getRoleIds()));
            u.setRoles(roles);
        }
        return u;
    }
}