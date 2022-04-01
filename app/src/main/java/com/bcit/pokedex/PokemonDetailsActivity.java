package com.bcit.pokedex;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;


import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

import java.util.HashMap;
import java.util.Map;

public class PokemonDetailsActivity extends AppCompatActivity {
    FirebaseFirestore db = FirebaseFirestore.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_details);
        ActionBar actionBar;
        actionBar = getSupportActionBar();
        ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#000000"));
        actionBar.setBackgroundDrawable(colorDrawable);

        updateDetails();

    }

    public void updateDetails(){
        //Get the pokemon that we clicked
        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();
        Pokemon.Root pokemon = (Pokemon.Root) bundle.getSerializable("POKEMON");

        PokemonModel PokemonModel = new PokemonModel(2, pokemon.name);
        PokemonPresenter PokemonPresenter = new PokemonPresenter(PokemonModel);
        PokemonDetails.Root pokemonDetail = PokemonPresenter.getDataFromModel2();

        TextView pokemonName = findViewById(R.id.textView_pokemon_details_name);
        TextView pokemonBMI = findViewById(R.id.textView_pokemon_details_bmi);
        TextView pokemonDescription = findViewById(R.id.textView_pokemon_details_description);
        ImageView pokemonImage = findViewById(R.id.imageView_pokemon_details_image);
        TextView pokemonType = findViewById(R.id.textView_pokemon_details_type);

        pokemonName.setText(pokemon.name.toUpperCase());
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

        String pokemonTypeString = "";

        for (int i = 0; i < pokemon.types.size(); i++) {
            pokemonTypeString = pokemonTypeString + pokemon.types.get(i).type.name;
            if (!(i == pokemon.types.size() - 1)) {
                pokemonTypeString = pokemonTypeString + ", ";
            }
        }

        pokemonTypeString = "Type: " + pokemonTypeString;

        pokemonType.setText(pokemonTypeString);

        HashMap<String, String> favourites = new HashMap<>();
        favourites.put("pokemon name", pokemon.name);
        favourites.put("type", pokemonTypeString);
        favourites.put("image", pokemon.sprites.front_default);

        addFavourites(favourites);
    }

    public void addFavourites(Map<String, String> favourites) {
        CheckBox fav = findViewById(R.id.checkBox_pokemon_details_favorites);

        fav.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (fav.isChecked()) {
                    System.out.println("Button checked");
                    loadFavouritesToDb(favourites);
                } else
                    System.out.println("Button unchecked");
            }

        });
    }

    public void loadFavouritesToDb(Map<String, String> favourites) {
        SharedPreferences userDocId = getSharedPreferences(LoginActivity.USER_KEY, Context.MODE_PRIVATE);
        String userDocID = userDocId.getString("userDocId", "");

        db.collection("users").document(userDocID)
                .collection("favourites")
                .add(favourites)
                .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                    @Override
                    public void onSuccess(DocumentReference documentReference) {
                        Log.d("Debug", "Doc added with id: " + documentReference.getId());
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("Debug", "Error adding document", e);
                    }
                });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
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
}