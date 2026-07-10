package org.acme;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello") //URL
@Produces(MediaType.TEXT_PLAIN)
@Consumes(MediaType.TEXT_PLAIN)
public class LeleiRessource {
    // private String i = "Vanderlei pinto sujoo";
    private int idade = 26;

    // @GET
    // @Produces (MediaType.TEXT_PLAIN)
    // public String getI(){
    //     return i;
    // }

    @GET
    public int getIdade(){
        return idade;
    }
    @POST
    public void addIdade(){
        idade++;
    }
    @DELETE
    public void removeIdade(){
        idade--;
    }

    @PUT
    public void setIdade(int idade){
        this.idade = idade;
    }


}
