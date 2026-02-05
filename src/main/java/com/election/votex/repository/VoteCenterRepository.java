package com.election.votex.repository;

import com.election.votex.model.VoteCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface VoteCenterRepository extends JpaRepository<VoteCenter, Long> {

    @Query("SELECT SUM(v.totalBooth) FROM VoteCenter v")
    Integer sumTotalBooth();
}
