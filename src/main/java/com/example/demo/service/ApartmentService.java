package com.example.demo.service;

import com.example.demo.model.Apartment;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApartmentService {

    private final JdbcTemplate jdbcTemplate;

    public ApartmentService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String SELECT_SQL =
            "SELECT ID, BUILDING_ID, APARTMENT_NUMBER, " +
                    "FLOOR, AREA, MONTHLY_RENT, " +
                    "IS_OCCUPIED AS OCCUPIED FROM APARTMENTS";


    public List<Apartment> getAllApartments() {
        return jdbcTemplate.query(
                SELECT_SQL + " ORDER BY ID",
                new BeanPropertyRowMapper<>(Apartment.class)
        );
    }


    public Apartment getApartmentById(int id) {

        List<Apartment> apartments = jdbcTemplate.query(
                SELECT_SQL + " WHERE ID = ?",
                new BeanPropertyRowMapper<>(Apartment.class),
                id
        );

        if (apartments.isEmpty()) {
            return null;
        }

        return apartments.get(0);
    }


    public void addApartment(Apartment apartment) {

        String sql = """
                INSERT INTO APARTMENTS
                (ID, BUILDING_ID, APARTMENT_NUMBER,
                FLOOR, AREA, MONTHLY_RENT, IS_OCCUPIED)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,
                apartment.getId(),
                apartment.getBuildingId(),
                apartment.getApartmentNumber(),
                apartment.getFloor(),
                apartment.getArea(),
                apartment.getMonthlyRent(),
                apartment.isOccupied()
        );
    }


    public boolean updateApartment(int id, Apartment apartment) {

        String sql = """
                UPDATE APARTMENTS SET
                BUILDING_ID = ?,
                APARTMENT_NUMBER = ?,
                FLOOR = ?,
                AREA = ?,
                MONTHLY_RENT = ?,
                IS_OCCUPIED = ?
                WHERE ID = ?
                """;

        int rows = jdbcTemplate.update(sql,
                apartment.getBuildingId(),
                apartment.getApartmentNumber(),
                apartment.getFloor(),
                apartment.getArea(),
                apartment.getMonthlyRent(),
                apartment.isOccupied(),
                id
        );

        return rows > 0;
    }

    public boolean deleteApartment(int id) {

        String sql = "DELETE FROM APARTMENTS WHERE ID = ?";

        int rows = jdbcTemplate.update(sql, id);

        return rows > 0;
    }
}