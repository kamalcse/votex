package com.election.votex.service;

import com.election.votex.model.Voter;
import com.election.votex.repository.VoterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VoterService {

    private final VoterRepository voterRepository;

    public VoterService(VoterRepository voterRepository) {
        this.voterRepository = voterRepository;
    }

    /* ---------- Save / Update ---------- */

    public Voter saveVoter(Voter voter) {

        // Check duplicate voterNo (for new voter)
        if (voter.getId() == null &&
                voterRepository.existsByVoterNo(voter.getVoterNo())) {
            throw new IllegalArgumentException(
                    "Voter number already exists: " + voter.getVoterNo()
            );
        }

        // Check duplicate voterNo (for update)
        if (voter.getId() != null) {
            Optional<Voter> existing =
                    voterRepository.findByVoterNo(voter.getVoterNo());

            if (existing.isPresent() &&
                    !existing.get().getId().equals(voter.getId())) {
                throw new IllegalArgumentException(
                        "Voter number already exists: " + voter.getVoterNo()
                );
            }
        }

        return voterRepository.save(voter);
    }

    /* ---------- Read ---------- */

    @Transactional(readOnly = true)
    public List<Voter> getAllVoters() {
        return voterRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Voter getVoterById(Long id) {
        return voterRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Voter not found with id: " + id)
                );
    }

    @Transactional(readOnly = true)
    public Optional<Voter> getVoterByVoterNo(String voterNo) {
        return voterRepository.findByVoterNo(voterNo);
    }

    /* ---------- Delete ---------- */

    public void deleteVoter(Long id) {
        if (!voterRepository.existsById(id)) {
            throw new IllegalArgumentException("Voter not found with id: " + id);
        }
        voterRepository.deleteById(id);
    }
}
