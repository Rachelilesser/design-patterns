//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("--- בדיקת Factory ---");
    Vehicle v1=VehicleFactory.createVehicle(VehicleType.Car,"red🚗",0);
    Vehicle v2=VehicleFactory.createVehicle(VehicleType.Bus,null,0);
    Vehicle v3=VehicleFactory.createVehicle(VehicleType.Motorcycle,null,50);

    v1.drive();
    v2.drive();
    v3.drive();
    System.out.println("-------------");
    DatabaseConnection db1= DatabaseConnection.getdatabaseConnection();
    System.out.println("-------------");
    DatabaseConnection db2= DatabaseConnection.getdatabaseConnection();


}

