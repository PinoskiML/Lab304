package lab304.lab304.repository;

import lab304.lab304.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer> {

    List<Flight> findByFlightNumber (String flightNumber);

    List<Flight> findByAircraftContaining(String aircraft);

    List<Flight>findByFlightMileageGreaterThan(Integer flightMileage);



}
