package com.farmconnect.model;

public class Buyer {

    private final int id;
    private final String name;

    public Buyer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Buyer ID: " + id
                + " | Buyer Name: " + name;
    }
}
