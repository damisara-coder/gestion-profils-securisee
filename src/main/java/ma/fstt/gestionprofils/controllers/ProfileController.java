package ma.fstt.gestionprofils.controllers;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.fstt.gestionprofils.entities.Profile;
import ma.fstt.gestionprofils.services.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/profiles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @GET
    public List<Profile> getAll() {
        return profileService.getAllProfiles();
    }

    @GET
    @Path("/{id}")
    public Profile getById(@PathParam("id") Long id) {
        return profileService.getProfileById(id);
    }

    @POST
    public Response create(Profile profile) {
        return Response.status(Response.Status.CREATED)
                .entity(profileService.createProfile(profile))
                .build();
    }

    @PUT
    @Path("/{id}")
    public Profile update(@PathParam("id") Long id, Profile profile) {
        return profileService.updateProfile(id, profile);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        profileService.deleteProfile(id);
        return Response.noContent().build();
    }

    // Affecter un droit à un profil
    @POST
    @Path("/{profileId}/droits/{droitId}")
    public Profile assignDroit(@PathParam("profileId") Long profileId,
                               @PathParam("droitId") Long droitId) {
        return profileService.assignDroitToProfile(profileId, droitId);
    }

    // Retirer un droit d'un profil
    @DELETE
    @Path("/{profileId}/droits/{droitId}")
    public Profile removeDroit(@PathParam("profileId") Long profileId,
                               @PathParam("droitId") Long droitId) {
        return profileService.removeDroitFromProfile(profileId, droitId);
    }
}