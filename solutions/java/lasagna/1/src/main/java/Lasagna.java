public class Lasagna {
    final int MINUTES_IN_OWEN = 40;
    final int MIN_PER_LAYER = 2;
    
    public int expectedMinutesInOven() {
        return MINUTES_IN_OWEN;
    }
    
    public int remainingMinutesInOven(int actualTimeInOwen) {
        return MINUTES_IN_OWEN - actualTimeInOwen;
    }

    public int preparationTimeInMinutes(int numOfLayers) {
        return numOfLayers * MIN_PER_LAYER;
    }

    public int totalTimeInMinutes(int numOfLayers, int minInOwen) {
        return numOfLayers * MIN_PER_LAYER + minInOwen;
    }
}
