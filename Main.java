public class Main {
    public static void main(String[] args) {
        Car kia = new Car.Builder("KIA", "Cerato")
                .color("White")
                .year(2023)
                .engineVolume(3.0)
                .automatic(true)
                .build();

        Car toyota = new Car.Builder("Toyota", "Land Cruiser")
                .color("White")
                .build();

        System.out.println(kia);
        System.out.println(toyota);
    }
}
