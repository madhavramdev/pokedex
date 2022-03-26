package com.bcit.pokedex;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class FavoritesActivity extends AppCompatActivity {
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faovurites);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        String[] testPokemons = {"pikachu", "bulbasaur", "charmander", "raichu", "snorlax"};
//        String[] songs = intent.getStringArrayExtra(MainActivity.KEY);
        setUpSpinner(testPokemons);
        GetPokemon();
    }

    public void setUpSpinner(String[] data) {


        Spinner spinner = findViewById(R.id.spinner_fav);
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, data);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(arrayAdapter);
    }

    void GetPokemon() {
        List<String> pokemon = new ArrayList<String>();

        db.collection("users").document().collection("favourites")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                Log.d("Debug", document.getData().toString());
                                pokemon.add(
                                        document.getData().get("pokemon name").toString()
                                        );
                            }
                        } else {
                            Log.w("Debug", "Error getting documents.", task.getException());
                        }
                        String[] peeps = pokemon.toArray(new String[pokemon.size()]);
                        RecyclerView recyclerView = findViewById(R.id.recylerView_fav);
                        FavRecylerAdapter favRecylerAdapter = new FavRecylerAdapter(peeps);
                        recyclerView.setAdapter(favRecylerAdapter);
                        recyclerView.setLayoutManager(new LinearLayoutManager(getBaseContext()));
                    }
                });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {


        switch (item.getItemId()) {
            case android.R.id.home:
                finish();
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}