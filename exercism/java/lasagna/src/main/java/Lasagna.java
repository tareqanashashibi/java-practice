public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public static int expectedMinutesInOven() {
        return 40;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public static int remainingMinutesInOven(int timeInOven) {
        int expectedMinutesInOven = expectedMinutesInOven();
        return expectedMinutesInOven - timeInOven;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public static int preparationTimeInMinutes(int numberOfLayers){
        return 2 * numberOfLayers;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public static int totalTimeInMinutes(int numberOfLayers, int timeInOven){
        int firstCalculation = preparationTimeInMinutes(numberOfLayers);
        return firstCalculation + timeInOven;
    }
}
