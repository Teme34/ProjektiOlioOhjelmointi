package com.example.projekti;


public class Lutemon {
    protected String name;
    protected String color;
    protected int attack;
    protected int defence;
    protected int experience;
    protected int health;
    protected int maxHealth;
    protected int id;
    protected int wins;
    protected int losses;
    private static int nextId = 0;

// getter methods
    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getHealth() {
        return health;
    }
// constructor
    public Lutemon(String name, String color, int attack, int defence, int health) {
        this.name = name;
        this.color = color;
        this.attack = attack;
        this.defence = defence;
        this.experience = 0;
        this.health = health;
        this.maxHealth = health;
        this.wins = 0;
        this.losses= 0;
        this.id = ++nextId;
    }

// method for training
    public void train() {
        experience += 1;
        attack += 1;
        maxHealth += 1;
        defence += 1;
        health = maxHealth;
    }

    public void resetHealth() {
        this.health = maxHealth;
    }
// all Lutemon gain 3 exp for winning because there is no level scaling system in place
    public void winnerMethod() {
        experience += 3;
        wins++;

    }

    public void loserMethod() {
        losses++;
    }

    public int getAttack() {
        return attack;
    }
    public int getDefence() {
        return defence;
    }

    public int getExperience() {
        return experience;
    }
    public int getMaxHealth() {
        return maxHealth;
    }

    public int getId() {
        return id;
    }

    public boolean isAlive() {
        return health > 0;
    }
// defence works purely by blocking the attack
    public void defend(int incomingAttack) {
        int damage = incomingAttack - defence;
        if (damage < 0) {
            damage = 0;
        }
        health -= damage;
        if (health < 0) {
            if (health < 0) {
                health = 0;
            }
        }
    }

}


