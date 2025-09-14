public class Car {
    private final String brand;
    private final String model;
    private final String color;
    private final int year;
    private final boolean automatic;
    private final double engineVolume;

    private Car(Builder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.color = builder.color;
        this.year = builder.year;
        this.automatic = builder.automatic;
        this.engineVolume = builder.engineVolume;
    }

    public static class Builder {
        private final String brand;
        private final String model;

        private String color = "Black";
        private int year = 2012;
        private boolean automatic = true;
        private double engineVolume = 4.0;

        public Builder(String brand, String model) {
            this.brand = brand;
            this.model = model;
        }

        public Builder color(String color) {
            this.color = color;
            return this;
        }

        public Builder year(int year) {
            this.year = year;
            return this;
        }

        public Builder automatic(boolean automatic) {
            this.automatic = automatic;
            return this;
        }

        public Builder engineVolume(double engineVolume) {
            this.engineVolume = engineVolume;
            return this;
        }

        public Car build() {
            validate();
            return new Car(this);
        }

        private void validate() {
            if (year < 1886) { // первая машина изобретена в 1886
                throw new IllegalArgumentException("Year must be >= 1886");
            }
            if (engineVolume <= 0) {
                throw new IllegalArgumentException("Engine volume must be positive");
            }
        }
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", color='" + color + '\'' +
                ", year=" + year +
                ", automatic=" + automatic +
                ", engineVolume=" + engineVolume +
                '}';
    }
}
