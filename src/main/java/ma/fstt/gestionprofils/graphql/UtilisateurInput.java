package ma.fstt.gestionprofils.graphql;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class UtilisateurInput {
    private String username;
    private String email;
    private String password;
    private Boolean enabled;
    private Long profileId;
    private List<Long> roleIds;
}