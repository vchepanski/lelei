package org.acme;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("movie")
public class MoviesResource {
    @Inject
    @RestClient
    MoviesService moviesService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String getMovies(){
        return moviesService.getMovies();
    }
}
