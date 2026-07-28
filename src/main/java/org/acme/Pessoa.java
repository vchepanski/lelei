package org.acme;

import io.quarkus.hibernate.orm.panache.PanacheEntity;

public class Pessoa extends PanacheEntity {
    public String name;
    public int anoNascimento;
}
