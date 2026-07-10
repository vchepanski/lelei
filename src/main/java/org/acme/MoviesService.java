package org.acme;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.GET;


    @RegisterRestClient(baseUri = "http://www.omdbapi.com/?i=tt3896198&apikey=b557808d")
public interface MoviesService {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String getMovies();
}
