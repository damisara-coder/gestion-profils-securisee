package ma.fstt.gestionprofils.controllers;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.fstt.gestionprofils.entities.Droit;
import ma.fstt.gestionprofils.services.DroitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/droits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DroitController {

    @Autowired
    private DroitService droitService;

    @GET
    public List<Droit> getAll() {
        return droitService.getAllDroits();
    }

    @GET
    @Path("/{id}")
    public Droit getById(@PathParam("id") Long id) {
        return droitService.getDroitById(id);
    }

    @POST
    public Response create(Droit droit) {
        return Response.status(Response.Status.CREATED)
                .entity(droitService.createDroit(droit))
                .build();
    }

    @PUT
    @Path("/{id}")
    public Droit update(@PathParam("id") Long id, Droit droit) {
        return droitService.updateDroit(id, droit);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        droitService.deleteDroit(id);
        return Response.noContent().build();
    }
}