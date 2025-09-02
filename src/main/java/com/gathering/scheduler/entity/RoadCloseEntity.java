package com.gathering.scheduler.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@Table(name = "info_road_close")
public class RoadCloseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ocrr_id")
    private String ocrrId;

    @Column(name = "latitude")
    private String latitude;

    @Column(name = "longitude")
    private String longitude;

    @Column(name = "heading")
    private Double heading;

    @Column(name = "link_id")
    private String linkId;

    @Column(name = "whole_lane")
    private int wholeLane;

    @Column(name = "block_lane")
    private String blockLane;

    @Column(name = "message")
    private String message;

    @Column(name = "reg_date", nullable = false, updatable = false)
    @CreationTimestamp
    private Timestamp regDate;
}
