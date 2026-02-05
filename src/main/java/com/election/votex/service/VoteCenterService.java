package com.election.votex.service;

import com.election.votex.model.Agent;
import com.election.votex.model.VoteCenter;
import com.election.votex.repository.VoteCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteCenterService {
    @Autowired
    private VoteCenterRepository voteCenterRepository;

    public List<VoteCenter> getAllVoteCenter() {
        return voteCenterRepository.findAll();
    }

    public void saveVoteCenter(VoteCenter voteCenter) {
        voteCenterRepository.save(voteCenter);
    }
}