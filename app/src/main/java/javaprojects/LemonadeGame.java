package javaprojects;

import java.util.Random;

public class LemonadeGame {
    
    private double money;
    private int lemons;
    private int sugar;
    private Recipe recipe;
    private double price;
    private int lemonadeCups;
    private int customerCount;
    private double lemonPrice = 1.00;
    private double sugarPrice = 0.50;

    //Porftolio 2: Rent
    private static final double dailyRent = 20.0;
    private boolean gameOver = false;

    //Portfolio 2:SupplyNDemand
    private static final double maxPrice = 10.0;

    //Portfolio 3:RACOONS
    private static final double defensePrice = 25.0;
    private boolean raccoonDefense = false;

    //Portfolio 3:Shop Upgrade
    private boolean shopUpgraded = false;
    private static final double upgradePrice = 50.0;
    private static final double ingredientDiscount = 0.20;
    private static final double customerMultiplier = 1.5;
    private static final double upgradedRent = 30.0;

    public LemonadeGame() {
        money = 100.0;
        lemons = 0;
        sugar = 0;
        //Portfolio 2:Realistic Volumes addon
        recipe = new Recipe(0, 0, 8.0);

        price = 0.0;
        lemonadeCups = 0;
    }

    public double getMoney() {
        return money;
    }

    public int getLemons() {
        return lemons;
    }

    public int getSugar() {
        return sugar;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public double getPrice() {
        return price;
    }

    public int getLemonadeCups() {
        return lemonadeCups;
    }

    public int getCustomerCount() {
        return customerCount;
    }

    //Portfolio 2: Fluctuating Prices & Portfolio 3:SHop Upgrade
    public double getLemonPrice() {

        if (shopUpgraded) {
            return lemonPrice * (1 - ingredientDiscount);
        }

        return lemonPrice;
    }

    public double getSugarPrice() {

        if (shopUpgraded) {
            return sugarPrice * (1 - ingredientDiscount);
        }

        return sugarPrice;
    }
    //^^^^^^^

    //Portfolio 2: Rent
    public double getNetWorth() {

        double lemonValue = lemons * 1.0;
        double sugarValue = sugar * 0.50;

        return money + lemonValue + sugarValue;
    }
    //^^^^^^^

    //Portfolio 2: Rent
    public boolean payRent() {
        if (gameOver) {
            return false;
        }

        money -= getDailyRent();

        if (getNetWorth() < 0) {
            gameOver = true;
        }

        return !gameOver;
    }
    //^^^^^^^

    //Portfolio 2: Rent
    public boolean checkGameOver() {
        return gameOver;
    }

    public boolean setPrice(double newPrice) {
        if (!Double.isFinite(newPrice) || newPrice < 0) {
            return false;
        }

        price = newPrice;
        return true;
    }
    //^^^^^^^

    //Portfolio 2:Realistic volumes update
    public boolean setRecipe(int lemons, int sugar, int water) {
        if (lemons < 0 || sugar < 0 || water < 0) {
            return false;
        }

        double totalVolume = lemons * 0.25 + sugar * 0.5 + water;

        if (totalVolume > 8.0) {
            return false;
        }

        double additionalWater = 8.0 - totalVolume;
        double finalWater = water + additionalWater;

        recipe = new Recipe(lemons, sugar, finalWater);

        return true;
    }
    //^^^^^^^

    public boolean makeLemonade(int pitchers) {

        if (pitchers <= 0 || recipe == null) {
            return false;
        }

        int lemonsNeeded = recipe.getLemons() * pitchers;
        int sugarNeeded = recipe.getSugar() * pitchers;

        if (lemonsNeeded > lemons || sugarNeeded > sugar) {
            return false;
        }

        lemons -= lemonsNeeded;
        sugar -= sugarNeeded;

        lemonadeCups += pitchers * 8;

        return true;
    }

    public int sellLemonade() {

        Random random = new Random();
        int customers = random.nextInt(500) + 1;

        //Portfolio 2:SupplyNDemand
        if (price == 0) {

            customerCount = lemonadeCups;

        } else if (price >= maxPrice) {
            customerCount = 0;
        } else {

            double multiplier = 1 - (price / maxPrice);
            customerCount = (int) Math.round(customers * multiplier);
        }
        //^^^^^^

        //Portfolio 3:Shop Upgrade
        if (shopUpgraded) {
            customerCount = (int) Math.round(
                customerCount * customerMultiplier
            );
        }
        //^^^^^^

        int cupsSold = Math.min(customerCount, lemonadeCups);

        money += cupsSold * price;

        lemonadeCups = 0;

        return cupsSold;

    }


    public boolean buyLemons(int amount) {

        double cost = amount * getLemonPrice();

        if (amount <= 0 || cost > money) {
            return false;
        }

        money -= cost;
        lemons += amount;

        return true;

    }

    public boolean buySugar(int amount) {

        double cost = amount * getSugarPrice();

        if (amount <= 0 || cost > money) {
            return false;
        }

        money -= cost;
        sugar += amount;

        return true;
    }

    //Portfolio 2: Fluctuating Prices
    public void updatePrices() {

        Random random = new Random();

        double lemonChange = -0.05 + random.nextDouble() * 0.10;
        double sugarChange = -0.05 + random.nextDouble() * 0.10;

        lemonPrice = lemonPrice * (1 + lemonChange);
        sugarPrice = sugarPrice * (1 + sugarChange);
    }
    //^^^^^^^

    //Portfolio 3: RACOON
    public void raccoonAttack() {

        if (!raccoonDefense) {
            lemons = lemons / 2;
            sugar = sugar / 2;
        }
    }

    public boolean buyRaccoonDefense() {

        if (raccoonDefense || money < defensePrice) {
            return false;
        }

        money -= defensePrice;
        raccoonDefense = true;

        return true;
    }

    public boolean hasRaccoonDefense() {
        return raccoonDefense;
    }

    public double getDefensePrice() {
        return defensePrice;
    }
    //^^^^^



    //Portfolio 3:Shop Upgrade
    public boolean upgradeShop() {

        if (shopUpgraded || money < upgradePrice) {
            return false;
        }

        money -= upgradePrice;
        shopUpgraded = true;

        return true;
    }

    public boolean isShopUpgraded() {
        return shopUpgraded;
    }

    public double getUpgradePrice() {
        return upgradePrice;
    }

    public double getDailyRent() {

        if (shopUpgraded) {
            return upgradedRent;
        }

        return dailyRent;
    }


}
