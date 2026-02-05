package com.election.votex.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Table(name = "t_agent")
@Data // Use Lombok or generate Getters/Setters manually
@ToString(exclude = "voteCenter")
@EqualsAndHashCode(exclude = "voteCenter")
public class Agent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String agentName;
    private String agentAddress;

    @Column(unique = true, length = 11)
    private String phone;

    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "center_id", nullable = false)
    private VoteCenter voteCenter;

    private boolean active = true;
}