package com.election.votex.service;

import com.election.votex.model.Location;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface LocationService {

    Location createLocation(String centerCode, Location location);

    List<Location> getLocationsByVoteCenter(String centerCode);

    Location getLocationById(Long locationId);

    void deleteLocation(Long locationId);
}

