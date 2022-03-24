package com.bcit.pokedex;

import java.util.ArrayList;

public class PokemonDetails {
    // import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
/* ObjectMapper om = new ObjectMapper();
Root root = om.readValue(myJsonString, Root.class); */
    public class Color{
        public String name;
        public String url;
    }

    public class EggGroup{
        public String name;
        public String url;
    }

    public class EvolutionChain{
        public String url;
    }

    public class Language{
        public String name;
        public String url;
    }

    public class Version{
        public String name;
        public String url;
    }

    public class FlavorTextEntry{
        public String flavor_text;
        public Language language;
        public Version version;
    }

    public class Genera{
        public String genus;
        public Language language;
    }

    public class Generation{
        public String name;
        public String url;
    }

    public class GrowthRate{
        public String name;
        public String url;
    }

    public class Habitat{
        public String name;
        public String url;
    }

    public class Name{
        public Language language;
        public String name;
    }

    public class Area{
        public String name;
        public String url;
    }

    public class PalParkEncounter{
        public Area area;
        public int base_score;
        public int rate;
    }

    public class Pokedex{
        public String name;
        public String url;
    }

    public class PokedexNumber{
        public int entry_number;
        public Pokedex pokedex;
    }

    public class Shape{
        public String name;
        public String url;
    }

    public class Pokemon{
        public String name;
        public String url;
    }

    public class Variety{
        public boolean is_default;
        public Pokemon pokemon;
    }

    public class Root{
        public int base_happiness;
        public int capture_rate;
        public Color color;
        public ArrayList<EggGroup> egg_groups;
        public EvolutionChain evolution_chain;
        public Object evolves_from_species;
        public ArrayList<FlavorTextEntry> flavor_text_entries;
        public ArrayList<Object> form_descriptions;
        public boolean forms_switchable;
        public int gender_rate;
        public ArrayList<Genera> genera;
        public Generation generation;
        public GrowthRate growth_rate;
        public Habitat habitat;
        public boolean has_gender_differences;
        public int hatch_counter;
        public int id;
        public boolean is_baby;
        public boolean is_legendary;
        public boolean is_mythical;
        public String name;
        public ArrayList<Name> names;
        public int order;
        public ArrayList<PalParkEncounter> pal_park_encounters;
        public ArrayList<PokedexNumber> pokedex_numbers;
        public Shape shape;
        public ArrayList<Variety> varieties;
    }


}
