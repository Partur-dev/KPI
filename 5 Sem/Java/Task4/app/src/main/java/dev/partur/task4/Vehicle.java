package dev.partur.task4;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {
    private final int maxSeats;
    private final List<T> passengers = new ArrayList<>();

    protected Vehicle(int maxSeats) {
        this.maxSeats = maxSeats;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void board(T passenger) {
        if (passengers.size() == maxSeats) {
            throw new IllegalStateException("Усі місця зайнято: " + this);
        }

        passengers.add(passenger);
    }

    public void unboard(T passenger) {
        if (!passengers.remove(passenger)) {
            throw new IllegalArgumentException(passenger + " не їде в " + getClass().getSimpleName());
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + getOccupiedSeats() + "/" + maxSeats + " " + passengers;
    }
}
