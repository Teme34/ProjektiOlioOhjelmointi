package com.example.projekti;

import java.util.ArrayList;

public class Storage {
    private static Storage storage = null;
    private ArrayList<Lutemon> lutemons = new ArrayList<>();

    private Storage() {
    }

    public static Storage getInstance() {
        if(storage == null) {
            storage = new Storage();
        }
        return storage;
    }
// id based getter for Lutemon
    public Lutemon getLutemon(int id) {
        for (Lutemon x : lutemons) {
            if (x.getId() == id) {
                return x;
            }
        }
        return null;
    }

    public void addLutemon(Lutemon lutemon) {
        lutemons.add(lutemon);
    }

    public ArrayList<Lutemon> getLutemons() {
        return lutemons;
    }
}
