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
@Table(name = "info_traffic_hourly_stat")
public class TrafficHourlyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "link_id")
    private String linkId;

    @Column(name = "stat_dt")
    private Timestamp statDt;

    private String tfvl;

    @Column(name = "sped_avg")
    private int spedAvg;

    @Column(name = "ocpy_rate")
    private int ocpyRate;

    @Column(name = "trvl_hh")
    private int trvlHh;

    @Column(name = "reg_date", nullable = false, updatable = false)
    @CreationTimestamp
    private Timestamp regDate;
}
