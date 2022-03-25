package com.bcit.pokedex;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.Random;

import jp.wasabeef.picasso.transformations.ColorFilterTransformation;

public class PokemonGameActivity extends AppCompatActivity {
    Pokemon.Root currentPokemon;
    int numberTries;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_game);

        Intent intent = getIntent();
        int randomPokemonNumber = intent.getIntExtra("Random Pokemon Number",0);
        System.out.println(randomPokemonNumber);
        Pokemon.Root pokemon = createPokemonObject(randomPokemonNumber);
        currentPokemon = pokemon;
        startGame(currentPokemon);
        Random rand = new Random();
        Button buttonRefresh = findViewById(R.id.button_game_refresh);
        buttonRefresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentPokemon = createPokemonObject(rand.nextInt(898));
                startGame(currentPokemon);
            }
        });

    }

    public Pokemon.Root createPokemonObject(int number) {
        PokemonModel PokemonModel = new PokemonModel(""+number);
        PokemonPresenter PokemonPresenter = new PokemonPresenter(PokemonModel);
        Pokemon.Root pokemon = PokemonPresenter.getDataFromModel1();
        return pokemon;
    }

    public void startGame(Pokemon.Root pokemon) {
        numberTries = 3;
        ImageView imageView = findViewById(R.id.imageView_game_image);
        ImageView prompt = findViewById(R.id.imageView_game);
        int i = 0;
        prompt.setImageResource(i);
        TextView tries = findViewById(R.id.textView_game_tries);
        tries.setText("3");
        Picasso.get().load(pokemon.sprites.other.officialArtwork.front_default)
                .transform(new ColorFilterTransformation(Color.parseColor("#000000"))).into(imageView);
    }

    public void makeGuess(View view) {
        System.out.println("test");
        EditText editText = findViewById(R.id.editText_game_guess);
        ImageView prompt = findViewById(R.id.imageView_game);
        TextView tries = findViewById(R.id.textView_game_tries);
        String userGuess = editText.getText().toString().toLowerCase();
        ImageView imageView = findViewById(R.id.imageView_game_image);

        if (userGuess.equals(currentPokemon.name)) {
            prompt.setImageResource(R.drawable.youwin);
            Picasso.get().load(currentPokemon.sprites.other.officialArtwork.front_default).into(imageView);
        } else {
            numberTries -= 1;
            tries.setText(""+numberTries);
        }

        if(numberTries == 0) {
            prompt.setImageResource(R.drawable.oops);
            Picasso.get().load(currentPokemon.sprites.other.officialArtwork.front_default);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Intent intent = new Intent(this, About.class);
        startActivity(intent);
        return super.onOptionsItemSelected(item);
    }
}