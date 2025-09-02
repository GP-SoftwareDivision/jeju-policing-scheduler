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
@Table(name = "info_rwis")
public class RwisEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "latitude")
    private String latitude;

    @Column(name = "longitude")
    private String longitude;

    @Column(name = "heading")
    private Double heading;

    @Column(name = "link_id")
    private String linkId;

    @Column(name = "visibility")
    private String visibility;

    @Column(name = "snow")
    private String snow;

    @Column(name = "road_temp")
    private String roadTemp;

    @Column(name = "water_film")
    private String waterFilm;

    @Column(name = "friction")
    private String friction;

    @Column(name = "code", length = 2)
    private String code;

    @Column(name = "reg_date", nullable = false, updatable = false)
    @CreationTimestamp
    private Timestamp regDate;
}
