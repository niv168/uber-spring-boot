package com.vidhi.project.uber.uberApp.repositories;

import com.vidhi.project.uber.uberApp.entities.Driver;
import com.vidhi.project.uber.uberApp.entities.User;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

//import java.lang.ScopedValue;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver,Long> {
    @Query(value = "select d.*,ST_Distance(d.current_location, :pickupLocation) AS distance " +
            "from Driver d " +
            "WHERE d.available=true AND ST_DWithin( d.current_location, :pickupLocation,10000) " +
            "ORDER BY distance "+
             "Limit 10",nativeQuery = true

    )
    List<Driver> findTenNearestDrivers(Point pickupLocation);


    @Query(value = "select d.* " +
            "from Driver d " +
            "WHERE d.available=true AND ST_DWithin( d.current_location, :pickupLocation,15000) " +
            "ORDER BY d.rating DESC "+
            "Limit 10",nativeQuery = true

    )
    List<Driver> findTenNearbyTopRatedDrivers( @Param("pickupLocation") Point pickupLocation);

    Optional<Driver> findByUser(User user);
}
