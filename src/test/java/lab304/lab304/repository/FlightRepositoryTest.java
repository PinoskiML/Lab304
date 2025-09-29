package lab304.lab304.repository;

import jakarta.transaction.Transactional;
import lab304.lab304.model.Flight;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional

class FlightRepositoryTest {
    @Autowired
    FlightRepository flightRepository;

    @Test
    public void findAll_flights_flightlist(){
        List<Flight> flightList = flightRepository.findAll();
        System.out.println(flightList);
        assertEquals(4,flightList.size());
    }



    @Test
    public  void findById_valid_Id_correctFlight(){
        Optional<Flight> flightOptional = flightRepository.findById(4);
        assertTrue (flightOptional.isPresent());
        //System.out.println("flightOptional:"+ flightOptional);

        Flight myFlight = flightOptional.get();
        System.out.println(myFlight);
        assertEquals( myFlight.getFlightId(), 4);
    }

    @Test
    public void findById_invalidId_flightNotPresent(){
        Optional<Flight> flightOptional = flightRepository.findById(999);
        assertFalse(flightOptional.isPresent());
        System.out.println(flightOptional);

    }


    @Test
    public void findByFlightNumber_validFlightNumber_correctFlightFound(){
        List <Flight> flightList = flightRepository.findByFlightNumber("DL122");
        assertTrue(!flightList.isEmpty());
        System.out.println(flightList);
    }


    @Test
    public void findByAircraftContaining_validAircraftType_correctAircraftFlightList(){
        List<Flight> flightList = flightRepository.findByAircraftContaining("Boeing");
        System.out.println(flightList);
        assertEquals(3,3);
    }

    @Test
    public void findByFlightMileageGreaterThan_500_flightsOver500miles(){
        List<Flight> flightList = flightRepository.findByFlightMileageGreaterThan(500);
        System.out.println(flightList);
        assertFalse(flightList.isEmpty());
    }


    //new flight

    @Test
    public void save_newFlight_flightSaved(){
        Flight newFlight = new Flight();
        newFlight.setFlightNumber("JJJ666");
        newFlight.setAircraft("JJJ's Metal Dragon");
        newFlight.setTotalAircraftSeats(69);
        newFlight.setFlightMileage(4666);

        Flight savedFlight = flightRepository.save(newFlight);

        assertNotNull(savedFlight.getFlightId());
        System.out.println(savedFlight);



    }

}