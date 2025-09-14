public class Main {
    public static void main(String[] args) {
        // Small House
        House smallHouse = new House.HouseBuilder()
                .setWalls("Wooden walls")
                .setRoof("Wooden roof")
                .setDoors(2)
                .setWindows(4)
                .setGarage(false)
                .build();

        // Bigger House
        House bigHouse = new House.HouseBuilder()
                .setWalls("Brick walls")
                .setRoof("Tile roof")
                .setDoors(4)
                .setWindows(8)
                .setGarage(true)
                .build();

        System.out.println(smallHouse);
        System.out.println(bigHouse);
    }
}
