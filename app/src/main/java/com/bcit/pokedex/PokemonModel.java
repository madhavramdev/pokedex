package com.bcit.pokedex;

import android.util.Log;

//import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PokemonModel {

    Pokemon.Root pokemon;
    PokemonDetails.Root pokemonDetails;


    public PokemonModel (String pokemonName) {
        String url = "https://pokeapi.co/api/v2/pokemon/" + pokemonName;
        Future<String> request = createHttpRequestForJson(url);
        //manage this async call
        String jsonString = null;
        try {
            jsonString = request.get();
        } catch (
                ExecutionException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

//        System.out.println(jsonString);
        jsonString = jsonString.replace("\"official-artwork\"","\"officialArtwork\"");
        this.pokemon = parseJsonPokemon(jsonString);
    }

    public PokemonModel (int constuctor2, String pokemonName) {
        String url = "https://pokeapi.co/api/v2/pokemon-species/" + pokemonName;
        Future<String> request = createHttpRequestForJson(url);
        //manage this async call
        String jsonString = null;
        try {
            jsonString = request.get();
        } catch (
                ExecutionException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

//        System.out.println(jsonString);
        this.pokemonDetails = parseJsonForDetails(jsonString);
    }

    Future<String> createHttpRequestForJson(String url) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        HttpHandler<String> httpHandler = new HttpHandler<String>(url);
        return executorService.submit((Callable<String>) httpHandler);
    }

    Pokemon.Root parseJsonPokemon(String jsonString) {
        if (jsonString != null) {
//            Log.e("PokemonModel", jsonString);
            Gson gson = new Gson();
            Pokemon.Root base = gson.fromJson(jsonString, Pokemon.Root.class);
            return base;
        } else {
            Log.e("PokemonModel", "json is null");
            return null;
        }

    }

    PokemonDetails.Root parseJsonForDetails(String jsonString) {
        if (jsonString != null) {
//            Log.e("PokemonModel", jsonString);
            Gson gson = new Gson();
            PokemonDetails.Root base = gson.fromJson(jsonString, PokemonDetails.Root.class);
            return base;
        } else {
            Log.e("PokemonModel", "json is null");
            return null;
        }

    }

    public Pokemon.Root getDataForPokemon() {
        return pokemon;
    }

    public PokemonDetails.Root getDataForDetails() {
        return pokemonDetails;
    }
}

