package br.udesc.ceavi.ppr.projeto.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CatalogoRestaurantes {
    private final List<Restaurante> restaurantes = new ArrayList<>();

    public void cadastrar(Restaurante r) { restaurantes.add(r); }
    public List<Restaurante> listar() { return Collections.unmodifiableList(restaurantes); }
}