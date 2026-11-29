package com.example.demo.service;

import com.example.demo.model.Apartment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApartmentService {

    private final List<Apartment> apartments =
            new ArrayList<>();

    public ApartmentService() {
        apartments.add(new Apartment(
                1, "B001", 101, 1, 45.5, 25000, true));

        apartments.add(new Apartment(
                2, "B001", 102, 1, 60, 32000, false));

        apartments.add(new Apartment(
                3, "B002", 201, 2, 75.5, 40000, true));
    }

    public List<Apartment> getAllApartments() {
        return apartments;
    }

    public Apartment getApartmentById(int id) {
        for (Apartment apartment : apartments) {
            if (apartment.getId() == id) {
                return apartment;
            }
        }
        return null;
    }

    public void addApartment(Apartment apartment) {
        apartments.add(apartment);
    }

    public boolean updateApartment(int id, Apartment apartment) {
        Apartment existing = getApartmentById(id);

        if (existing == null) {
            return false;
        }

        existing.setBuildingId(apartment.getBuildingId());
        existing.setApartmentNumber(apartment.getApartmentNumber());
        existing.setFloor(apartment.getFloor());
        existing.setArea(apartment.getArea());
        existing.setMonthlyRent(apartment.getMonthlyRent());
        existing.setOccupied(apartment.isOccupied());

        return true;
    }

    public boolean deleteApartment(int id) {
        return apartments.removeIf(
                apartment -> apartment.getId() == id);
    }
}