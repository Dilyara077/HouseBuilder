public class Main {
    public static void main(String[] args) {
        House myHouse = new House.Builder()
                .setFloors(2)
                .setWindows(10)
                .setGarage(true)
                .setGarden(false)
                .build();

        System.out.println(myHouse);
    }
}
