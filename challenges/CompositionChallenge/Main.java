public class Main {

    public static void main (String[] args) {
        SmartKitchen smartKitchenApp = new SmartKitchen();

        smartKitchenApp.addWater();
        smartKitchenApp.pourMilk();
        smartKitchenApp.loadDishWasher();
        smartKitchenApp.doKitchenWork();
    }
}
