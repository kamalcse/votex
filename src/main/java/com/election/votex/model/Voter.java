package com.election.votex.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Data
@ToString(exclude = "voteCenter")
@EqualsAndHashCode(exclude = "voteCenter")
public class Voter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "voter_name", nullable = false)
    private String voterName;

    @Column(name = "father_name", nullable = false)
    private String fatherName;

    @Column(name = "mother_name", nullable = false)
    private String motherName;

    @Column(name = "voter_no", nullable = false, unique = true)
    private String voterNo;

    @Column(name = "voter_serial", nullable = false)
    private String voterSerial;

    @Column(name = "nid_number")
    private String nidNumber;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "gender")
    private String gender;

    @Column(name = "mobile")
    private String mobile;

    /* -------- Address Breakdown -------- */

    @Column(name = "union_name", nullable = false)
    private String unionName;

    @Column(name = "ward_name", nullable = false)
    private String wardName;

    @Column(name = "other_address")
    private String otherAddress;

    /* -------- Relationship -------- */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "center_id", nullable = true)
    private VoteCenter voteCenter;
}
