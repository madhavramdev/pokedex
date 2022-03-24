package com.bcit.pokedex;


public class PokemonPresenter {

    private final PokemonModel PokemonModel;


    public PokemonPresenter(PokemonModel PokemonModel) {
        this.PokemonModel = PokemonModel;
    }

    public Pokemon.Root getDataFromModel1(){
        Pokemon.Root pokemon = PokemonModel.getDataForPokemon();
        return pokemon;
    }

    public PokemonDetails.Root getDataFromModel2(){
        PokemonDetails.Root pokemonDetails = PokemonModel.getDataForDetails();
        return pokemonDetails;
    }
}