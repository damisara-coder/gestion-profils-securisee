package ma.fstt.gestionprofils.controllers;

import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
@ApplicationPath("/api")
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        register(AuthController.class);
        register(ProfileController.class);
        register(DroitController.class);
        register(RoleController.class);
    }
}