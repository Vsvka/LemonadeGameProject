package javaprojects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class LemonadeGameTest {

    @Test
    public void testStartingMoney() {
        LemonadeGame game = new LemonadeGame();

        assertEquals(100.0, game.getMoney(), 0.001);
    }

    @Test
    public void testBuyLemons() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.buyLemons(10));
        assertEquals(90.0, game.getMoney(), 0.001);
        assertEquals(10, game.getLemons());
    }

    @Test
    public void testNotEnoughMoney() {
        LemonadeGame game = new LemonadeGame();

        assertFalse(game.buyLemons(200));
        assertEquals(100.0, game.getMoney(), 0.001);
        assertEquals(0, game.getLemons());
    }

    @Test
    public void testInvalidLemonAmount() {
        LemonadeGame game = new LemonadeGame();

        assertFalse(game.buyLemons(0));
        assertFalse(game.buyLemons(-5));

        assertEquals(100.0, game.getMoney(), 0.001);
        assertEquals(0, game.getLemons());
    }

     @Test
    public void testBuySugar() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.buySugar(10));
        assertEquals(95.0, game.getMoney(), 0.001);
        assertEquals(10, game.getSugar());
    }

    @Test
    public void testNotEnoughMoneyForSugar() {
        LemonadeGame game = new LemonadeGame();

        assertFalse(game.buySugar(201));
        assertEquals(100.0, game.getMoney(), 0.001);
        assertEquals(0, game.getSugar());
    }

    @Test
    public void testInvalidSugarAmount() {
        LemonadeGame game = new LemonadeGame();

        assertFalse(game.buySugar(0));
        assertFalse(game.buySugar(-5));

        assertEquals(100.0, game.getMoney(), 0.001);
        assertEquals(0, game.getSugar());
    }

    @Test
    public void testBuyBothIngredients() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.buyLemons(10));
        assertTrue(game.buySugar(10));

        assertEquals(85.0, game.getMoney(), 0.001);
        assertEquals(10, game.getLemons());
        assertEquals(10, game.getSugar());
    }

    @Test
    public void testStartingRecipe() {
        LemonadeGame game = new LemonadeGame();

        assertEquals(0, game.getRecipe().getLemons());
        assertEquals(0, game.getRecipe().getSugar());
        assertEquals(8.0, game.getRecipe().getWater(), 0.001);
    }

    @Test
    public void testSetRecipe() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.setRecipe(4, 2, 6));

        assertEquals(4, game.getRecipe().getLemons());
        assertEquals(2, game.getRecipe().getSugar());
        assertEquals(6, game.getRecipe().getWater());
    }

    @Test
    public void testInvalidRecipe() {
        LemonadeGame game = new LemonadeGame();

        assertFalse(game.setRecipe(-1, 2, 6));
        assertFalse(game.setRecipe(4, -2, 6));
        assertFalse(game.setRecipe(4, 2, -6));

        assertEquals(0, game.getRecipe().getLemons());
        assertEquals(0, game.getRecipe().getSugar());
        assertEquals(8.0, game.getRecipe().getWater(), 0.001);
    }

    @Test
    public void testChangeRecipe() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.setRecipe(4, 2, 5));
        assertTrue(game.setRecipe(6, 3, 4));

        assertEquals(6, game.getRecipe().getLemons());
        assertEquals(3, game.getRecipe().getSugar());
        assertEquals(5.0, game.getRecipe().getWater(), 0.001);
    }
    
    @Test
    public void testStartingPrice() {
        LemonadeGame game = new LemonadeGame();

        assertEquals(0.0, game.getPrice(), 0.001);
    }

    @Test
    public void testSetPrice() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.setPrice(1.50));
        assertEquals(1.50, game.getPrice(), 0.001);
    }

    @Test
    public void testInvalidPrice() {
        LemonadeGame game = new LemonadeGame();

        assertFalse(game.setPrice(-2.00));
        assertFalse(game.setPrice(Double.NaN));
        assertFalse(game.setPrice(Double.POSITIVE_INFINITY));
        assertEquals(0.0, game.getPrice(), 0.001);
    }
    
    @Test
    public void testMakeLemonade() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(20);
        game.buySugar(10);
        game.setRecipe(4, 2, 6);
        assertTrue(game.makeLemonade(3));
        assertEquals(8, game.getLemons());
        assertEquals(4, game.getSugar());
        assertEquals(24, game.getLemonadeCups());
    }

    @Test
    public void testNotEnoughIngredients() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(5);
        game.buySugar(2);
        game.setRecipe(4, 2, 6);
        assertFalse(game.makeLemonade(2));
        assertEquals(5, game.getLemons());
        assertEquals(2, game.getSugar());
        assertEquals(0, game.getLemonadeCups());
    }

    @Test
    public void testMakeLemonadeWithStartingRecipe() {
        LemonadeGame game = new LemonadeGame();

        assertEquals(0, game.getRecipe().getLemons());
        assertEquals(0, game.getRecipe().getSugar());
        assertEquals(8.0, game.getRecipe().getWater(), 0.001);
        assertTrue(game.makeLemonade(1));
        assertEquals(8, game.getLemonadeCups());
    }

    @Test
    public void testInvalidPitcherAmount() {
        LemonadeGame game = new LemonadeGame();

        game.setRecipe(4, 2, 6);
        assertFalse(game.makeLemonade(0));
        assertFalse(game.makeLemonade(-3));
        assertEquals(0, game.getLemonadeCups());
    }

    @Test
    public void testSellLemonadeWithoutStock() {
        LemonadeGame game = new LemonadeGame();

        game.setPrice(2.00);
        assertEquals(0, game.sellLemonade());
        assertEquals(100.0, game.getMoney(), 0.001);
    }

    @Test
    public void testSellLemonadeWithOneCup() {
        LemonadeGame game = new LemonadeGame();

        game.setRecipe(1, 1, 1);
        game.buyLemons(1);
        game.buySugar(1);
        game.makeLemonade(1);
        game.setPrice(2.00);

        double moneyBeforeSales = game.getMoney();
        int cupsSold = game.sellLemonade();

        assertTrue(cupsSold >= 0);
        assertTrue(cupsSold <= 8);
        assertEquals(moneyBeforeSales + cupsSold * 2.00,
        game.getMoney(), 0.001);
        assertEquals(0, game.getLemonadeCups());
    }


    @Test
    public void testIngredientsRemainAfterSales() {
    LemonadeGame game = new LemonadeGame();

    game.buyLemons(10);
    game.buySugar(10);
    game.setRecipe(2, 2, 4);
    game.makeLemonade(1);
    game.sellLemonade();
    assertEquals(8, game.getLemons());
    assertEquals(8, game.getSugar());
    assertEquals(0, game.getLemonadeCups());

    }

    @Test
    public void testCannotSellMoreThanAvailable() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(1);
        game.buySugar(1);
        game.setRecipe(1, 1, 1);
        game.setPrice(2.00);

        game.makeLemonade(1);

        double moneyBefore = game.getMoney();

        int cupsSold = game.sellLemonade();

        assertTrue(cupsSold >= 0);
        assertTrue(cupsSold <= 8);

        assertEquals(moneyBefore + cupsSold * 2.00,
                    game.getMoney(), 0.001);

        assertEquals(0, game.getLemonadeCups());
    }

    @Test
    public void testCustomerCount() {
        LemonadeGame game = new LemonadeGame();
        
        game.setPrice(5.0);
        game.sellLemonade();

        assertTrue(game.getCustomerCount() >= 1);
        assertTrue(game.getCustomerCount() <= 500);
    }

    //Portfolio 2:Rent

    @Test
    public void testDailyRent() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.payRent());
        assertEquals(80.0, game.getMoney(), 0.001);
        assertFalse(game.checkGameOver());
    }

    @Test
    public void testNetWorth() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(10);
        game.buySugar(10);

        assertEquals(100.0, game.getNetWorth(), 0.001);

        game.payRent();

        assertEquals(80.0, game.getNetWorth(), 0.001);
    }

    @Test
    public void testGameContinuesAtZero() {
        LemonadeGame game = new LemonadeGame();

        for (int i = 0; i < 5; i++) {
            assertTrue(game.payRent());
        }

        assertEquals(0.0, game.getNetWorth(), 0.001);
        assertFalse(game.checkGameOver());
    }

    @Test
    public void testBankruptcy() {
        LemonadeGame game = new LemonadeGame();

        for (int i = 0; i < 6; i++) {
            game.payRent();
        }

        assertEquals(-20.0, game.getNetWorth(), 0.001);
        assertTrue(game.checkGameOver());
    }

    @Test
    public void testNoRentAfterBankruptcy() {
        LemonadeGame game = new LemonadeGame();

        for (int i = 0; i < 6; i++) {
            game.payRent();
        }

        assertFalse(game.payRent());
        assertEquals(-20.0, game.getMoney(), 0.001);
    }

    //Portfolio 2: SuppluNDemand

    @Test
    public void testFreeLemonadeSellsOut() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(2);
        game.buySugar(2);
        game.setRecipe(1, 1, 6);
        game.makeLemonade(2);
        game.setPrice(0.0);

        int cupsSold = game.sellLemonade();

        assertEquals(16, cupsSold);
        assertEquals(0, game.getLemonadeCups());
        assertEquals(97.0, game.getMoney(), 0.001);
    }

    @Test
    public void testMaximumPriceNoSales() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(2);
        game.buySugar(2);
        game.setRecipe(1, 1, 6);
        game.makeLemonade(2);
        game.setPrice(10.0);

        int cupsSold = game.sellLemonade();

        assertEquals(0, game.getCustomerCount());
        assertEquals(0, cupsSold);
        assertEquals(97.0, game.getMoney(), 0.001);
    }

    @Test
    public void testAboveMaximumPriceNoSales() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(2);
        game.buySugar(2);
        game.setRecipe(1, 1, 6);
        game.makeLemonade(2);
        game.setPrice(15.0);

        int cupsSold = game.sellLemonade();

        assertEquals(0, game.getCustomerCount());
        assertEquals(0, cupsSold);
        assertEquals(97.0, game.getMoney(), 0.001);
    }

    @Test
    public void testNormalPriceSales() {
        LemonadeGame game = new LemonadeGame();

        game.buyLemons(2);
        game.buySugar(2);
        game.setRecipe(1, 1, 6);
        game.makeLemonade(2);
        game.setPrice(5.0);

        double moneyBefore = game.getMoney();

        int cupsSold = game.sellLemonade();

        assertTrue(game.getCustomerCount() >= 1);
        assertTrue(game.getCustomerCount() <= 250);
        assertTrue(cupsSold >= 0);
        assertTrue(cupsSold <= 16);

        assertEquals(Math.min(game.getCustomerCount(), 16),
                     cupsSold);

        assertEquals(moneyBefore + cupsSold * 5.0,
                     game.getMoney(), 0.001);
    }

    //Portfolio 2:Realistic Volumes

    @Test
    public void testRecipeAutomaticallyAddsWater() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.setRecipe(4, 2, 5));

        assertEquals(4, game.getRecipe().getLemons());
        assertEquals(2, game.getRecipe().getSugar());
        assertEquals(6.0, game.getRecipe().getWater(), 0.001);
    }

    @Test
    public void testRecipeExactlyEightCups() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.setRecipe(4, 2, 6));

        assertEquals(6.0, game.getRecipe().getWater(), 0.001);
    }

    @Test
    public void testRecipeOverEightCupsRejected() {
        LemonadeGame game = new LemonadeGame();

        assertTrue(game.setRecipe(4, 2, 5));

        assertFalse(game.setRecipe(8, 4, 6));

        assertEquals(4, game.getRecipe().getLemons());
        assertEquals(2, game.getRecipe().getSugar());
        assertEquals(6.0, game.getRecipe().getWater(), 0.001);
    }

    //Portfolio 2: Fluctuating Prices
    @Test
    public void testStartingIngredientPrices() {
        LemonadeGame game = new LemonadeGame();

        assertEquals(1.00, game.getLemonPrice(), 0.001);
        assertEquals(0.50, game.getSugarPrice(), 0.001);
    }

    @Test
    public void testLemonPriceFluctuation() {
        LemonadeGame game = new LemonadeGame();

        double previousPrice = game.getLemonPrice();

        game.updatePrices();

        double newPrice = game.getLemonPrice();

        assertTrue(newPrice >= previousPrice * 0.95);
        assertTrue(newPrice <= previousPrice * 1.05);
    }

    @Test
    public void testSugarPriceFluctuation() {
        LemonadeGame game = new LemonadeGame();

        double previousPrice = game.getSugarPrice();

        game.updatePrices();

        double newPrice = game.getSugarPrice();

        assertTrue(newPrice >= previousPrice * 0.95);
        assertTrue(newPrice <= previousPrice * 1.05);
    }

    @Test
    public void testPricesChangeFromPreviousDay() {
        LemonadeGame game = new LemonadeGame();

        for (int day = 1; day <= 10; day++) {

            double previousLemonPrice = game.getLemonPrice();
            double previousSugarPrice = game.getSugarPrice();

            game.updatePrices();

            assertTrue(game.getLemonPrice() >= previousLemonPrice * 0.95);
            assertTrue(game.getLemonPrice() <= previousLemonPrice * 1.05);

            assertTrue(game.getSugarPrice() >= previousSugarPrice * 0.95);
            assertTrue(game.getSugarPrice() <= previousSugarPrice * 1.05);
        }
    }

    @Test
    public void testBuyingIngredientsWithFluctuatingPrices() {
        LemonadeGame game = new LemonadeGame();

        game.updatePrices();

        double lemonPrice = game.getLemonPrice();
        double sugarPrice = game.getSugarPrice();

        double startingMoney = game.getMoney();

        assertTrue(game.buyLemons(5));
        assertTrue(game.buySugar(4));

        double expectedMoney = startingMoney - (5 * lemonPrice) - (4 * sugarPrice);
        
        assertEquals(expectedMoney, game.getMoney(), 0.001);
    }


    //Portfolio 3:RACOONS
    @Test
    public void testRaccoonAttack() {

        LemonadeGame game = new LemonadeGame();
        game.buyLemons(10);
        game.buySugar(20);
        game.raccoonAttack();

        assertEquals(5, game.getLemons());
        assertEquals(10, game.getSugar());
    }

    @Test
    public void testRaccoonAttackOddAmounts() {

        LemonadeGame game = new LemonadeGame();
        game.buyLemons(7);
        game.buySugar(9);
        game.raccoonAttack();

        assertEquals(3, game.getLemons());
        assertEquals(4, game.getSugar());
    }

    @Test
    public void testRaccoonAttackEmptyInventory() {

        LemonadeGame game = new LemonadeGame();
        game.raccoonAttack();

        assertEquals(0, game.getLemons());
        assertEquals(0, game.getSugar());
    }

    @Test
    public void testBuyRaccoonDefense() {

        LemonadeGame game = new LemonadeGame();

        assertFalse(game.hasRaccoonDefense());
        assertTrue(game.buyRaccoonDefense());
        assertTrue(game.hasRaccoonDefense());
        assertEquals(75.0, game.getMoney(), 0.001);
    }

    @Test
    public void testDuplicateRaccoonDefense() {

        LemonadeGame game = new LemonadeGame();

        assertTrue(game.buyRaccoonDefense());
        assertFalse(game.buyRaccoonDefense());
        assertEquals(75.0, game.getMoney(), 0.001);
    }

    @Test
    public void testNotEnoughMoneyForDefense() {

        LemonadeGame game = new LemonadeGame();
        game.buyLemons(80);

        assertFalse(game.buyRaccoonDefense());
        assertFalse(game.hasRaccoonDefense());
        assertEquals(20.0, game.getMoney(), 0.001);
    }

    @Test
    public void testProtectedInventory() {

        LemonadeGame game = new LemonadeGame();

        game.buyLemons(10);
        game.buySugar(20);
        assertTrue(game.buyRaccoonDefense());
        game.raccoonAttack();
        game.raccoonAttack();

        assertEquals(10, game.getLemons());
        assertEquals(20, game.getSugar());
    }

    //Portfolio 3:Shop Upgrade
    @Test
    public void testUpgradeShop() {

        LemonadeGame game = new LemonadeGame();

        assertFalse(game.isShopUpgraded());
        assertTrue(game.upgradeShop());
        assertTrue(game.isShopUpgraded());
        assertEquals(50.0, game.getMoney(), 0.001);
    }

    @Test
    public void testDuplicateUpgrade() {

        LemonadeGame game = new LemonadeGame();

        assertTrue(game.upgradeShop());
        assertFalse(game.upgradeShop());
        assertEquals(50.0, game.getMoney(), 0.001);
    }

    @Test
    public void testNotEnoughMoneyForUpgrade() {

        LemonadeGame game = new LemonadeGame();
        game.buyLemons(60);

        assertFalse(game.upgradeShop());
        assertFalse(game.isShopUpgraded());
        assertEquals(40.0, game.getMoney(), 0.001);
    }

    @Test
    public void testUpgradedIngredientPrices() {

        LemonadeGame game = new LemonadeGame();
        game.upgradeShop();

        assertEquals(0.80, game.getLemonPrice(), 0.001);
        assertEquals(0.40, game.getSugarPrice(), 0.001);
    }

    @Test
    public void testDiscountedPurchases() {

        LemonadeGame game = new LemonadeGame();
        game.upgradeShop();

        assertTrue(game.buyLemons(10));
        assertTrue(game.buySugar(10));

        assertEquals(38.0, game.getMoney(), 0.001);
        assertEquals(10, game.getLemons());
        assertEquals(10, game.getSugar());
    }

    @Test
    public void testUpgradedRent() {

        LemonadeGame game = new LemonadeGame();
        assertEquals(20.0, game.getDailyRent(), 0.001);
        game.upgradeShop();

        assertEquals(30.0, game.getDailyRent(), 0.001);
        assertTrue(game.payRent());
        assertEquals(20.0, game.getMoney(), 0.001);
    }

    @Test
    public void testUpgradedCustomerCount() {
        
        LemonadeGame game = new LemonadeGame();

        game.upgradeShop();
        game.setPrice(0.0);
        game.makeLemonade(10);

        int cupsSold = game.sellLemonade();

        assertEquals(120, game.getCustomerCount());
        assertEquals(80, cupsSold);
    }
}
