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
    Random rand = new Random();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_game);

        Intent intent = getIntent();
        int randomPokemonNumber = intent.getIntExtra("Random Pokemon Number",0);
        EditText nameGuess = findViewById(R.id.editText_game_guess);
        Pokemon.Root pokemon = createPokemonObject(randomPokemonNumber);
        currentPokemon = pokemon;
        startGame(currentPokemon);
        Button buttonRefresh = findViewById(R.id.button_game_refresh);
        buttonRefresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentPokemon = createPokemonObject(rand.nextInt(898));
                nameGuess.setText("");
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
        TextView nameReveal = findViewById(R.id.textView_game_reveal);
        nameReveal.setText("Who's that Pokemon?");
        ImageView imageView = findViewById(R.id.imageView_game_imagePokemon);
        ImageView prompt = findViewById(R.id.imageView_game);
        int i = 0;
        prompt.setImageResource(i);
        TextView tries = findViewById(R.id.textView_game_tries);
        tries.setText("Tries: " + numberTries );
        Button buttonGuess = (Button)findViewById(R.id.button_game_guess);
        buttonGuess.setEnabled(true);
        Picasso.get().load(pokemon.sprites.other.officialArtwork.front_default)
                .transform(new ColorFilterTransformation(Color.parseColor("#000000"))).into(imageView);
    }

    public void makeGuess(View view) {

        EditText editText = findViewById(R.id.editText_game_guess);
        ImageView prompt = findViewById(R.id.imageView_game);
        TextView tries = findViewById(R.id.textView_game_tries);
        String userGuess = editText.getText().toString().toLowerCase();
        ImageView imageView = findViewById(R.id.imageView_game_imagePokemon);
        TextView nameReveal = findViewById(R.id.textView_game_reveal);
        Button buttonGuess = (Button)findViewById(R.id.button_game_guess);
        nameReveal.setText("Who's that Pokemon?");

        if (userGuess.equals(currentPokemon.name)) {
            prompt.setImageResource(R.drawable.youwin);
            Picasso.get().load(currentPokemon.sprites.other.officialArtwork.front_default).into(imageView);
            nameReveal.setText("It's" +" "+ currentPokemon.name.toUpperCase());

        } else {
            numberTries -= 1;
            tries.setText("Tries: "+numberTries);
        }

        if(numberTries == 0) {
            prompt.setImageResource(R.drawable.oops);
            Picasso.get().load(currentPokemon.sprites.other.officialArtwork.front_default).into(imageView);
            nameReveal.setText("It's" +" "+ currentPokemon.name.toUpperCase());
            tries.setText("Play Again!");
            buttonGuess.setEnabled(false);


        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId())
        {
            case android.R.id.home:
                finish();
                break;

            case R.id.menu_pokeball:
                Intent intent = new Intent(this, FavoritesActivity.class);
                startActivity(intent);
        }
        return super.onOptionsItemSelected(item);
    }

    public void goToPokemon (View view) {

        Intent intent = new Intent(this, PokemonDetailsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("POKEMON", currentPokemon);
        intent.putExtras(bundle);
        startActivity(intent);
    }


}