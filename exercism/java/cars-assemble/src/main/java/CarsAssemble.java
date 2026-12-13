public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double numberOfCars = speed * 221;
        if (speed >= 1 && speed <= 4 ){
            return numberOfCars * 1;
        } else if (speed >= 5 && speed <= 8 ) {
            return numberOfCars * 0.9;
        }
        else if (speed == 9 ) {
            return numberOfCars * 0.8;
        }  else if (speed == 10 ) {
            return numberOfCars * 0.77;
        } else {
            return 0;
        }

    }

    public int workingItemsPerMinute(int speed) {
        double numberOfCars = speed * 221;
        if (speed >= 1 && speed <= 4 ){
            numberOfCars = numberOfCars * 1;

        } else if (speed >= 5 && speed <= 8 ) {
            numberOfCars =  numberOfCars * 0.9;
        }
        else if (speed == 9 ) {
            numberOfCars = numberOfCars * 0.8;
        }  else if (speed == 10 ) {
            numberOfCars = numberOfCars * 0.77;
        } else {
            return 0;
        }
        return (int) numberOfCars /60;
    }
}
