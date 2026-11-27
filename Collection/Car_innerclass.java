package Collection;



public class Car_innerclass {

    String carName = "BMW";
    class Engine {
      String engineType = "Petrol";

        void samplemethod() {
            System.out.println("Car Name: " + carName);
            System.out.println("Engine Type: " + engineType);
        }
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Car_innerclass car = new Car_innerclass();
        Car_innerclass.Engine engine = car.new Engine();
        engine.samplemethod();
    }
}