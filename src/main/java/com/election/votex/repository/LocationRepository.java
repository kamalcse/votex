package com.election.votex.repository;

import com.election.votex.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {

    // Find all locations under a vote center
    List<Location> findByVoteCenterId(Long voteCenterId);

    // Optional: check duplicate location name within a vote center
    boolean existsByLocationNameAndVoteCenterId(String locationName, Long voteCenterId);
}
