package org.acme;


import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;


@Path("/pessoa")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PessoaResource {
    @GET
    public Pessoa getPessoa(Pessoa pessoa){
        pessoa.id = null;
        pessoa.name = pessoa.name;
        pessoa.anoNascimento = pessoa.anoNascimento;

        return pessoa;
    }

    @POST
    public Pessoa addPessoa(Pessoa pessoa){
        pessoa.id = null;
        pessoa.name = pessoa.name;
        pessoa.anoNascimento = pessoa.anoNascimento;

        return pessoa;
    }
}
