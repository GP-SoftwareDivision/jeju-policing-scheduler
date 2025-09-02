package com.gathering.scheduler.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@Table(name = "info_road_event")
public class RoadEventEntity {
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

    @Column(name = "code", length = 5)
    private String code;

    @Column(name = "reg_date", nullable = false, updatable = false)
    @CreationTimestamp
    private Timestamp regDate;
}
