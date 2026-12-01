package dev.partur.task4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {
    @Test
    void busCarriesAnyKindOfPassenger() {
        Bus bus = new Bus();
        bus.board(new Human("Олена"));
        bus.board(new Firefighter("Петро"));
        bus.board(new Policeman("Андрій"));

        assertEquals(3, bus.getOccupiedSeats());
        assertEquals(30, bus.getMaxSeats());
    }

    @Test
    void taxiCarriesAnyKindOfPassenger() {
        Taxi taxi = new Taxi();
        taxi.board(new Human("Марія"));
        taxi.board(new Firefighter("Петро"));
        taxi.board(new Policeman("Олег"));

        assertEquals(3, taxi.getOccupiedSeats());
    }

    @Test
    void fireTruckCarriesFirefighters() {
        FireTruck truck = new FireTruck();
        for (int i = 0; i < truck.getMaxSeats(); i++) {
            truck.board(new Firefighter("Пожежник " + i));
        }

        assertEquals(truck.getMaxSeats(), truck.getOccupiedSeats());
    }

    @Test
    void policeCarCarriesPolicemen() {
        PoliceCar car = new PoliceCar();
        car.board(new Policeman("Ігор"));

        assertEquals(1, car.getOccupiedSeats());
    }

    @Test
    void boardingFullVehicleThrows() {
        Taxi taxi = new Taxi();
        for (int i = 0; i < taxi.getMaxSeats(); i++) {
            taxi.board(new Human("Пасажир " + i));
        }

        assertThrows(IllegalStateException.class, () -> taxi.board(new Human("Зайвий")));
        assertEquals(taxi.getMaxSeats(), taxi.getOccupiedSeats());
    }

    @Test
    void unboardingFreesSeat() {
        PoliceCar car = new PoliceCar();
        Policeman policeman = new Policeman("Ігор");
        car.board(policeman);

        car.unboard(policeman);

        assertEquals(0, car.getOccupiedSeats());
    }

    @Test
    void unboardingAbsentPassengerThrows() {
        Bus bus = new Bus();
        bus.board(new Human("Олена"));

        assertThrows(IllegalArgumentException.class, () -> bus.unboard(new Human("Олена")));
        assertEquals(1, bus.getOccupiedSeats());
    }

    @Test
    void roadCountsHumansInAllVehicles() {
        Bus bus = new Bus();
        bus.board(new Human("Олена"));
        bus.board(new Policeman("Андрій"));
        FireTruck truck = new FireTruck();
        truck.board(new Firefighter("Василь"));
        PoliceCar car = new PoliceCar();

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(truck);
        road.addCarToRoad(car);

        assertEquals(3, road.getCountOfHumans());
    }

    @Test
    void emptyRoadHasNoHumans() {
        assertEquals(0, new Road().getCountOfHumans());
    }
}
