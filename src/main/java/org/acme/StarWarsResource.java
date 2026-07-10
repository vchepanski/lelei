package org.acme;

import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/starwars")
public class StarWarsResource {

    @Inject
    @RestClient
    StarWarsService starWarsService;
    @Timeout
    @GET
    @Path("/starships")
    @Produces(MediaType.APPLICATION_JSON)
    public String getStarships() {
        return starWarsService.getStarships();
    }

//     @GET
//     @Path("/planets")
//     @Produces(MediaType.APPLICATION_JSON)
//     public String getPlanets() {
//         return starWarsService.getPlanets();
//     }
}
