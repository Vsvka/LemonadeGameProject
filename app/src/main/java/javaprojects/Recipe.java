package javaprojects;

public class Recipe {

    private int lemons;
    private int sugar;
    private double water;

    public Recipe(int lemons, int sugar, double water) {
        this.lemons = lemons;
        this.sugar = sugar;
        this.water = water;
    }
    
    public int getLemons() {
        return lemons;
    }

    public int getSugar() {
        return sugar;
    }

    public double getWater() {
        return water;
    }
    
}
