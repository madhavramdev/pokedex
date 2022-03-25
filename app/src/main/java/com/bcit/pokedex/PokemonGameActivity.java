package com.bcit.pokedex;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class PokemonGameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_game);

        Intent intent = getIntent();
        int randomPokemonNumber = intent.getIntExtra("Random Pokemon Number",0);
        System.out.println(randomPokemonNumber);
    }
}