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
@Table(name = "info_vvms")
public class VvmsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "latitude")
    private String latitude;

    @Column(name = "longitude")
    private String longitude;

    @Column(name = "heading")
    private Double heading;

    @Column(name = "link_id")
    private String linkId;

    @Column(name = "base_type")
    private String baseType;

    @Column(name = "road_type")
    private int roadType;

    @Column(name = "location_info")
    private String locationInfo;

    @Column(name = "reg_date", nullable = false, updatable = false)
    @CreationTimestamp
    private Timestamp regDate;
}
