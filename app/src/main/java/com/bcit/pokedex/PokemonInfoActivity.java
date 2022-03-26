package com.bcit.pokedex;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;

import java.util.Random;

public class PokemonInfoActivity extends AppCompatActivity {

    int idClass = 0;
    Pokemon.Root pokemonMain;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActionBar actionBar;
        actionBar = getSupportActionBar();
        ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#000000"));

        actionBar.setBackgroundDrawable(colorDrawable);
        setContentView(R.layout.activity_pokemon_info);
        EditText pokemonSearch = findViewById(R.id.editText_pokemon_search);
        ImageView pokemonImage = findViewById(R.id.imageView_main_pokemon_image);
        ImageView pokemonSprite = findViewById(R.id.imageButton_main_current);
        ImageView pokemonSpriteNext = findViewById(R.id.imageButton_main_after);
        ImageView pokemonSpritePrevious = findViewById(R.id.imageButton_main_previous);


        PokemonModel PokemonModel = new PokemonModel("25");
        PokemonPresenter PokemonPresenter = new PokemonPresenter(PokemonModel);
        Pokemon.Root pokemon = PokemonPresenter.getDataFromModel1();

        //Current pokemon in view
        idClass = pokemon.id;
        String urlSpriteNext = pokemon.sprites.front_default;
        String urlSpritePrevious = pokemon.sprites.front_default;

        urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(idClass+1));
        urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(idClass-1));

        Picasso.get().load(pokemon.sprites.other.officialArtwork.front_default).into(pokemonImage);
        Picasso.get().load(pokemon.sprites.front_default).fit().centerCrop().into(pokemonSprite);
        Picasso.get().load(urlSpriteNext).fit().centerCrop().into(pokemonSpriteNext);
        Picasso.get().load(urlSpritePrevious).fit().centerCrop().into(pokemonSpritePrevious);

        pokemonSearch.setText("Type pokemon name/number");
        pokemonMain = pokemon;
        System.out.println(pokemonMain.name);

    }

    public void onClickButton(View view) {
        EditText pokemonSearch = findViewById(R.id.editText_pokemon_search);
        ImageView pokemonImage = findViewById(R.id.imageView_main_pokemon_image);
        ImageView pokemonSprite = findViewById(R.id.imageButton_main_current);
        ImageView pokemonSpriteNext = findViewById(R.id.imageButton_main_after);
        ImageView pokemonSpritePrevious = findViewById(R.id.imageButton_main_previous);

        String pokemonToFind = pokemonSearch.getText().toString();

        PokemonModel PokemonModel = new PokemonModel(pokemonToFind);
        PokemonPresenter PokemonPresenter = new PokemonPresenter(PokemonModel);
        Pokemon.Root pokemon = PokemonPresenter.getDataFromModel1();

        //Current pokemon in view
        idClass = pokemon.id;
        String urlSpriteNext = pokemon.sprites.front_default;
        String urlSpritePrevious = pokemon.sprites.front_default;
        if(idClass == 1) {
            urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(idClass+1));
            urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(898));
        }else if (idClass == 898) {
            urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(1));
            urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(idClass-1));
        }
        else {
            urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(idClass+1));
            urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(idClass-1));
        }

        Picasso.get().load(pokemon.sprites.other.officialArtwork.front_default).into(pokemonImage);
        Picasso.get().load(pokemon.sprites.front_default).fit().centerCrop().into(pokemonSprite);
        Picasso.get().load(urlSpriteNext).fit().centerCrop().into(pokemonSpriteNext);
        Picasso.get().load(urlSpritePrevious).fit().centerCrop().into(pokemonSpritePrevious);

        pokemonSearch.setText(pokemon.name);
        pokemonMain = pokemon;

    }
    public void onClickNext (View view){
        //Updates to knew pokemon by grabbing new api
        if(idClass == 898) {
            idClass = 1;
        } else
            idClass += 1;
        String pokemonToFind = ""+(idClass);

        EditText pokemonSearch = findViewById(R.id.editText_pokemon_search);
        ImageView pokemonImage = findViewById(R.id.imageView_main_pokemon_image);
        ImageView pokemonSprite = findViewById(R.id.imageButton_main_current);
        ImageView pokemonSpriteNext = findViewById(R.id.imageButton_main_after);
        ImageView pokemonSpritePrevious = findViewById(R.id.imageButton_main_previous);

        PokemonModel PokemonModel = new PokemonModel(pokemonToFind);
        PokemonPresenter PokemonPresenter = new PokemonPresenter(PokemonModel);
        Pokemon.Root pokemon = PokemonPresenter.getDataFromModel1();

        String urlSpriteNext = pokemon.sprites.front_default;
        String urlSpritePrevious = pokemon.sprites.front_default;
        if(idClass == 1) {
            urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(idClass+1));
            urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(898));
        } else {
            urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(idClass+1));
            urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(idClass-1));
        }

        Picasso.get().load(pokemon.sprites.other.officialArtwork.front_default).into(pokemonImage);
        Picasso.get().load(pokemon.sprites.front_default).fit().centerCrop().into(pokemonSprite);
        Picasso.get().load(urlSpriteNext).fit().centerCrop().into(pokemonSpriteNext);
        Picasso.get().load(urlSpritePrevious).fit().centerCrop().into(pokemonSpritePrevious);

        pokemonSearch.setText(pokemon.name);
        pokemonMain = pokemon;
    }

    public void onClickPrevious (View view){
        //Updates to knew pokemon by grabbing new api
        if(idClass == 1) {
            idClass = 898;
        } else
            idClass -= 1;
        String pokemonToFind = ""+(idClass);

        EditText pokemonSearch = findViewById(R.id.editText_pokemon_search);
        ImageView pokemonImage = findViewById(R.id.imageView_main_pokemon_image);
        ImageView pokemonSprite = findViewById(R.id.imageButton_main_current);
        ImageView pokemonSpriteNext = findViewById(R.id.imageButton_main_after);
        ImageView pokemonSpritePrevious = findViewById(R.id.imageButton_main_previous);

        PokemonModel PokemonModel = new PokemonModel(pokemonToFind);
        PokemonPresenter PokemonPresenter = new PokemonPresenter(PokemonModel);
        Pokemon.Root pokemon = PokemonPresenter.getDataFromModel1();

        String urlSpriteNext = pokemon.sprites.front_default;
        String urlSpritePrevious = pokemon.sprites.front_default;
        if(idClass == 1) {
            urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(idClass+1));
            urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(898));
        } else {
            urlSpriteNext = urlSpriteNext.replace(""+idClass, ""+(idClass+1));
            urlSpritePrevious = urlSpritePrevious.replace(""+idClass, ""+(idClass-1));
        }

        Picasso.get().load(pokemon.sprites.other.officialArtwork.front_default).into(pokemonImage);
        Picasso.get().load(pokemon.sprites.front_default).fit().centerCrop().into(pokemonSprite);
        Picasso.get().load(urlSpriteNext).fit().centerCrop().into(pokemonSpriteNext);
        Picasso.get().load(urlSpritePrevious).fit().centerCrop().into(pokemonSpritePrevious);

        pokemonSearch.setText(pokemon.name);
        pokemonMain = pokemon;
    }

    public void goToPokemon (View view) {
        Intent intent = new Intent(this, PokemonDetailsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("POKEMON", pokemonMain);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void goToGame(View view) {
        Random r = new Random();
        int randomNumber = r.nextInt(898) +1;
        Intent intent = new Intent(this, PokemonGameActivity.class);
        intent.putExtra("Random Pokemon Number", randomNumber);
        startActivity(intent);

    }

    public void GoToFav(View view){

        Intent intent = new Intent(this, FavoritesActivity.class);

        startActivity(intent);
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