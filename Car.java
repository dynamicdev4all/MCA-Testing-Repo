public class Car {
    // Class members or instance variables
    String BrandName;
    String carName;
    String _fuelType;
    static Car obj = null;

    // constructor
    private Car(String brandname, String carName, String fuelType) {
        BrandName = brandname;
        this.carName = carName;
        _fuelType = fuelType;
    }

    static Car creatSingleObject(String brandname, String carName, String fuelType) {
        if(obj == null){
            obj = new Car(brandname, carName, fuelType);
        }
        return obj;
    }
}
