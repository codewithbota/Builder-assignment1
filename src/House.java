public class House {
    private String walls;
    private String roof;
    private int doors;
    private int windows;
    private boolean garage;

    // private constructor
    private House(HouseBuilder builder) {
        this.walls = builder.walls;
        this.roof = builder.roof;
        this.doors = builder.doors;
        this.windows = builder.windows;
        this.garage = builder.garage;
    }

    // nested Builder class
    public static class HouseBuilder {
        private String walls;
        private String roof;
        private int doors;
        private int windows;
        private boolean garage;



        public HouseBuilder setWalls(String walls) {
            this.walls = walls;
            return this;
        }

        public HouseBuilder setRoof(String roof) {
            this.roof = roof;
            return this;
        }

        public HouseBuilder setDoors(int doors) {
            this.doors = doors;
            return this;
        }

        public HouseBuilder setWindows(int windows) {
            this.windows = windows;
            return this;
        }

        public HouseBuilder setGarage(boolean garage) {
            this.garage = garage;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
    @Override // override toString to print the house info
    public String toString() {
        return "House [walls=" + walls +
                ", roof=" + roof +
                ", doors=" + doors +
                ", windows=" + windows +
                ", garage=" + garage + "]";
    }
}
