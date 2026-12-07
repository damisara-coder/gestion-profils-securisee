package ma.fstt.gestionprofils.controllers;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import ma.fstt.gestionprofils.entities.Role;
import ma.fstt.gestionprofils.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/roles")
@Produces(MediaType.APPLICATION_JSON)
public class RoleController {

    @Autowired
    private RoleRepository roleRepository;

    @GET
    public List<Role> getAll() {
        return roleRepository.findAll();
    }
}