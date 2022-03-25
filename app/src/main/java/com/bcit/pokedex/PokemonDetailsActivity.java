package com.bcit.pokedex;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;
public class PokemonDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_details);
        ActionBar actionBar;
        actionBar = getSupportActionBar();
        ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#000000"));

        actionBar.setBackgroundDrawable(colorDrawable);
        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();
        Pokemon.Root pokemon = (Pokemon.Root) bundle.getSerializable("POKEMON");

        PokemonModel PokemonModel = new PokemonModel(2, pokemon.name);
        PokemonPresenter PokemonPresenter = new PokemonPresenter(PokemonModel);
        PokemonDetails.Root pokemonDetail = PokemonPresenter.getDataFromModel2();

        TextView pokemonName = findViewById(R.id.textView_pokemon_name);
        TextView pokemonBMI = findViewById(R.id.textView_pokemon_height_weight);
        TextView pokemonDescription = findViewById(R.id.textView_pokemon_description);
        ImageView pokemonImage = findViewById(R.id.imageView_pokemonInfo_image);
        TextView pokemonType = findViewById(R.id.textView_pokemon_type);

        pokemonName.setText(pokemon.name);
        String weightAndHeight = "Weight: " + pokemon.weight / 10 + "kg" + "    " + "Height: " + pokemon.height * 10 + "cm";
        pokemonBMI.setText(weightAndHeight);

        Picasso.get().load(pokemon.sprites.other.officialArtwork.front_default).into(pokemonImage);

        String description = "Description:";
        int descriptionCounter = 0;

        for (int k = 0; k < pokemonDetail.flavor_text_entries.size(); k++) {
            if (pokemonDetail.flavor_text_entries.get(k).language.name.equals("en") && descriptionCounter < 3) {
                description += pokemonDetail.flavor_text_entries.get(k).flavor_text + "\n";
                descriptionCounter++;
            }

        }

        description = description.replace("\n", " ");

        pokemonDescription.setText(description);

        String pokemonTypeString = "Type: ";

        for (int i = 0; i < pokemon.types.size(); i++) {
            pokemonTypeString = pokemonTypeString + pokemon.types.get(i).type.name;
            if (!(i == pokemon.types.size() - 1)) {
                pokemonTypeString = pokemonTypeString + ", ";
            }
        }

        pokemonType.setText(pokemonTypeString);

        addFavourites();

    }

    public void addFavourites() {
        CheckBox fav = findViewById(R.id.checkBox_fav_details);

        fav.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (fav.isChecked()) {
                    fav.setBackgroundColor(Color.parseColor("#f5e642"));
                    System.out.println("Button checked");
                } else
                    System.out.println("Button unchecked");
            }

        });
    }
}