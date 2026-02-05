package com.election.votex.repository;

import com.election.votex.model.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VoterRepository extends JpaRepository<Voter, Long> {

    Optional<Voter> findByVoterNo(String voterNo);

    boolean existsByVoterNo(String voterNo);
}
