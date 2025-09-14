class House {
    private final int floors;
    private final int windows;
    private final boolean hasGarage;
    private final boolean hasGarden;

    // Private constructor: только через Builder
    private House(int floors, int windows, boolean hasGarage, boolean hasGarden) {
        this.floors = floors;
        this.windows = windows;
        this.hasGarage = hasGarage;
        this.hasGarden = hasGarden;
    }

    // Вложенный Builder
    static class Builder {
        private int floors;
        private int windows;
        private boolean hasGarage;
        private boolean hasGarden;

        public Builder setFloors(int floors) {
            this.floors = floors;
            return this;
        }

        public Builder setWindows(int windows) {
            this.windows = windows;
            return this;
        }

        public Builder setGarage(boolean hasGarage) {
            this.hasGarage = hasGarage;
            return this;
        }

        public Builder setGarden(boolean hasGarden) {
            this.hasGarden = hasGarden;
            return this;
        }

        public House build() {
            return new House(floors, windows, hasGarage, hasGarden);
        }
    }

    @Override
    public String toString() {
        return "House [floors=" + floors + ", windows=" + windows +
                ", garage=" + hasGarage + ", garden=" + hasGarden + "]";
    }
}
