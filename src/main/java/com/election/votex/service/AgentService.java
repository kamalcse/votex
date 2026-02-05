package com.election.votex.service;

import com.election.votex.model.Agent;
import com.election.votex.repository.AgentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AgentService {
    @Autowired
    private AgentRepository agentRepository;

    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }

    public Agent saveAgent(Agent agent) {

        Long centerId = agent.getVoteCenter().getId();
        int agentCount = agentRepository.findByVoteCenterId(centerId).size();

        if (agentCount >= 10) {
            throw new RuntimeException("This center already has maximum agents");
        }

        return agentRepository.save(agent);
    }
}