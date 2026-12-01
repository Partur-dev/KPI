package dev.partur.task4;

public class App {
    public static void main(String[] args) {
        Bus bus = new Bus();
        bus.board(new Human("Олена"));
        bus.board(new Firefighter("Петро"));
        bus.board(new Policeman("Андрій"));

        Taxi taxi = new Taxi();
        Human taxiPassenger = new Human("Марія");
        taxi.board(taxiPassenger);
        taxi.board(new Policeman("Олег"));

        FireTruck fireTruck = new FireTruck();
        fireTruck.board(new Firefighter("Василь"));
        fireTruck.board(new Firefighter("Степан"));
        // fireTruck.board(new Policeman("Ігор")); // compile error

        PoliceCar policeCar = new PoliceCar();
        policeCar.board(new Policeman("Ігор"));
        // policeCar.board(new Human("Ганна")); // compile error

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        road.carsInRoad.forEach(System.out::println);
        System.out.println("Людей на дорозі: " + road.getCountOfHumans());

        taxi.unboard(taxiPassenger);
        System.out.println("Після висадки з таксі: " + taxi);

        try {
            taxi.unboard(taxiPassenger);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        try {
            for (int i = 0; i < 5; i++) {
                taxi.board(new Human("Пасажир " + i));
            }
        } catch (IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
