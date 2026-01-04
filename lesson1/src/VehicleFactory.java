public class VehicleFactory {
    public static Vehicle createVehicle(VehicleType type, String info,int g) {
        switch (type) {
            case Car:
                return new Car(info); //
            case Bus:
                return new Bus();     //
            case Motorcycle:
                //
                return new Motorcycle(g);
            default:
                return null;
        }
    }
}