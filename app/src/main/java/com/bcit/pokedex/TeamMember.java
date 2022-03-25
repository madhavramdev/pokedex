package com.bcit.pokedex;

import java.io.Serializable;

public class TeamMember implements Serializable {

    String name;
    int id;
    String description;

    public TeamMember(String name, int id, String description){
        this.name = name;
        this.id = id;
        this.description = description;
    }

    public String getName(){
        return name;
    }

    public int getId(){
        return id;
    }

    public String getDescription(){
        return description;
    }
}
