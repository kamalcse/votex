package com.election.votex.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "t_vote_center")
@Data
@ToString(exclude = {"agents", "locations"})
@EqualsAndHashCode(exclude = {"agents", "locations"})
public class VoteCenter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String centerCode;

    @Column(nullable = false)
    private String centerName;

    @OneToMany(mappedBy = "voteCenter", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Location> locations;

    private int totalBooth; // optional (3–10)

    @OneToMany(mappedBy = "voteCenter", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Agent> agents;

    // getters & setters

    public void addAgent(Agent agent) {
        agents.add(agent);
        agent.setVoteCenter(this);
    }

    public void removeAgent(Agent agent) {
        agents.remove(agent);
        agent.setVoteCenter(null);
    }

    public void addLocation(Location location) {
        locations.add(location);
        location.setVoteCenter(this);
    }

    public void removeLocation(Location location) {
        locations.remove(location);
        location.setVoteCenter(null);
    }
}
