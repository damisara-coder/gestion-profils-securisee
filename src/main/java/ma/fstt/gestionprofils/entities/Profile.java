package ma.fstt.gestionprofils.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code; // ex: "ADMIN_METIER", "CONSULTANT"

    private String libelle;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "profile_droits",
            joinColumns = @JoinColumn(name = "profile_id"),
            inverseJoinColumns = @JoinColumn(name = "droit_id")
    )
    private Set<Droit> droits = new HashSet<>();
}
