package com.bcit.pokedex;


import java.io.Serializable;
import java.util.ArrayList;

public class Pokemon implements Serializable {
    // import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
/* ObjectMapper om = new ObjectMapper();
Root root = om.readValue(myJsonString, Root.class); */


    public class Ability2 implements Serializable{
        public String name;
        public String url;
    }

    public class Ability implements Serializable{
        public Ability ability;
        public boolean is_hidden;
        public int slot;
    }

    public class Form implements Serializable{
        public String name;
        public String url;
    }

    public class Version implements Serializable{
        public String name;
        public String url;
    }

    public class GameIndice implements Serializable{
        public int game_index;
        public Version version;
    }

    public class Move2 implements Serializable{
        public String name;
        public String url;
    }

    public class MoveLearnMethod implements Serializable{
        public String name;
        public String url;
    }

    public class VersionGroup implements Serializable{
        public String name;
        public String url;
    }

    public class VersionGroupDetail implements Serializable{
        public int level_learned_at;
        public MoveLearnMethod move_learn_method;
        public VersionGroup version_group;
    }

    public class Move implements Serializable{
        public Move move;
        public ArrayList<VersionGroupDetail> version_group_details;
    }

    public class Species implements Serializable{
        public String name;
        public String url;
    }

    public class DreamWorld implements Serializable{
        public String front_default;
        public Object front_female;
    }

    public class Home implements Serializable{
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class OfficialArtwork implements Serializable{
        public String front_default;
    }

    public class Other implements Serializable{
        public DreamWorld dream_world;
        public Home home;
        public OfficialArtwork officialArtwork;

    }

    public class RedBlue implements Serializable{
        public String back_default;
        public String back_gray;
        public String back_transparent;
        public String front_default;
        public String front_gray;
        public String front_transparent;
    }

    public class Yellow implements Serializable{
        public String back_default;
        public String back_gray;
        public String back_transparent;
        public String front_default;
        public String front_gray;
        public String front_transparent;
    }

    public class GenerationI implements Serializable{
//        @JsonProperty("red-blue")
        public RedBlue redBlue;
        public Yellow yellow;
    }

    public class Crystal implements Serializable{
        public String back_default;
        public String back_shiny;
        public String back_shiny_transparent;
        public String back_transparent;
        public String front_default;
        public String front_shiny;
        public String front_shiny_transparent;
        public String front_transparent;
    }

    public class Gold implements Serializable{
        public String back_default;
        public String back_shiny;
        public String front_default;
        public String front_shiny;
        public String front_transparent;
    }

    public class Silver implements Serializable{
        public String back_default;
        public String back_shiny;
        public String front_default;
        public String front_shiny;
        public String front_transparent;
    }

    public class GenerationIi implements Serializable{
        public Crystal crystal;
        public Gold gold;
        public Silver silver;
    }

    public class Emerald implements Serializable{
        public String front_default;
        public String front_shiny;
    }

    public class FireredLeafgreen implements Serializable{
        public String back_default;
        public String back_shiny;
        public String front_default;
        public String front_shiny;
    }

    public class RubySapphire implements Serializable{
        public String back_default;
        public String back_shiny;
        public String front_default;
        public String front_shiny;
    }

    public class GenerationIii implements Serializable{
        public Emerald emerald;
//        @JsonProperty("firered-leafgreen")
        public FireredLeafgreen fireredLeafgreen;
//        @JsonProperty("ruby-sapphire")
        public RubySapphire rubySapphire;
    }

    public class DiamondPearl implements Serializable{
        public String back_default;
        public Object back_female;
        public String back_shiny;
        public Object back_shiny_female;
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class HeartgoldSoulsilver implements Serializable{
        public String back_default;
        public Object back_female;
        public String back_shiny;
        public Object back_shiny_female;
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class Platinum implements Serializable{
        public String back_default;
        public Object back_female;
        public String back_shiny;
        public Object back_shiny_female;
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class GenerationIv implements Serializable{
//        @JsonProperty("diamond-pearl")
        public DiamondPearl diamondPearl;
//        @JsonProperty("heartgold-soulsilver")
        public HeartgoldSoulsilver heartgoldSoulsilver;
        public Platinum platinum;
    }

    public class Animated implements Serializable{
        public String back_default;
        public Object back_female;
        public String back_shiny;
        public Object back_shiny_female;
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class BlackWhite implements Serializable{
        public Animated animated;
        public String back_default;
        public Object back_female;
        public String back_shiny;
        public Object back_shiny_female;
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class GenerationV implements Serializable{
//        @JsonProperty("black-white")
        public BlackWhite blackWhite;
    }

    public class OmegarubyAlphasapphire implements Serializable{
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class XY implements Serializable{
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class GenerationVi implements Serializable{
//        @JsonProperty("omegaruby-alphasapphire")
        public OmegarubyAlphasapphire omegarubyAlphasapphire;
//        @JsonProperty("x-y")
        public XY xY;
    }

    public class Icons implements Serializable{
        public String front_default;
        public Object front_female;
    }

    public class UltraSunUltraMoon implements Serializable{
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
    }

    public class GenerationVii implements Serializable{
        public Icons icons;
//        @JsonProperty("ultra-sun-ultra-moon")
        public UltraSunUltraMoon ultraSunUltraMoon;
    }

    public class GenerationViii implements Serializable{
        public Icons icons;
    }

    public class Versions implements Serializable{
//        @JsonProperty("generation-i")
        public GenerationI generationI;
//        @JsonProperty("generation-ii")
        public GenerationIi generationIi;
//        @JsonProperty("generation-iii")
        public GenerationIii generationIii;
//        @JsonProperty("generation-iv")
        public GenerationIv generationIv;
//        @JsonProperty("generation-v")
        public GenerationV generationV;
//        @JsonProperty("generation-vi")
        public GenerationVi generationVi;
//        @JsonProperty("generation-vii")
        public GenerationVii generationVii;
//        @JsonProperty("generation-viii")
        public GenerationViii generationViii;
    }

    public class Sprites implements Serializable{
        public String back_default;
        public Object back_female;
        public String back_shiny;
        public Object back_shiny_female;
        public String front_default;
        public Object front_female;
        public String front_shiny;
        public Object front_shiny_female;
        public Other other;
        public Versions versions;
    }

    public class Stat2 implements Serializable{
        public String name;
        public String url;
    }

    public class Stat implements Serializable{
        public int base_stat;
        public int effort;
        public Stat stat;
    }

    public class Type2 implements Serializable{
        public String name;
        public String url;
    }

    public class Type implements Serializable{
        public int slot;
        public Type2 type;
    }

    public class Root implements Serializable {
        public ArrayList<Ability> abilities;
        public int base_experience;
        public ArrayList<Form> forms;
        public ArrayList<GameIndice> game_indices;
        public int height;
        public ArrayList<Object> held_items;
        public int id;
        public boolean is_default;
        public String location_area_encounters;
        public ArrayList<Move> moves;
        public String name;
        public int order;
        public ArrayList<Object> past_types;
        public Species species;
        public Sprites sprites;
        public ArrayList<Stat> stats;
        public ArrayList<Type> types;
        public int weight;
    }

}