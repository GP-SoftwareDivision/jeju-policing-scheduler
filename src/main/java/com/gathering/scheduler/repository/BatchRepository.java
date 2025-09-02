package com.gathering.scheduler.repository;

import com.gathering.scheduler.entity.TrafficHourlyEntity;
import com.gathering.scheduler.entity.TrafficRealTime;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.time.LocalDateTime;
import java.util.List;


@Repository
public class BatchRepository{
    private JdbcTemplate jdbcTemplate;

    public BatchRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public void saveTrafficHourlyStat(List<TrafficHourlyEntity> list) {
        LocalDateTime now = LocalDateTime.now();
        String sql = "INSERT INTO info_traffic_hourly_stat (link_id, stat_dt, tfvl, sped_avg, ocpy_rate, trvl_hh, reg_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, now()) " +
                "ON CONFLICT (link_id, stat_dt) DO NOTHING";

        jdbcTemplate.batchUpdate(
            sql,
            list,
            1000,
            (PreparedStatement ps, TrafficHourlyEntity entity) -> {
                ps.setString(1, entity.getLinkId());
                ps.setTimestamp(2, entity.getStatDt());
                ps.setString(3, entity.getTfvl());
                ps.setInt(4, entity.getSpedAvg());
                ps.setInt(5, entity.getOcpyRate());
                ps.setInt(6, entity.getTrvlHh());
            }
        );
    }


    @Transactional
    public void saveTrafficRealtime(List<TrafficRealTime> list) {
        LocalDateTime now = LocalDateTime.now();
        String sql = "INSERT INTO info_traffic_realtime_stat (link_id, prcn_dt, tfvl, sped_avg, ocpy_rate, trvl_hh, reg_date)" +
                "VALUES (?, ?, ?, ?, ?, ?, now()) " +
                "ON CONFLICT (link_id, prcn_dt) DO NOTHING";

        jdbcTemplate.batchUpdate(
            sql,
            list,
            1000,
            (PreparedStatement ps, TrafficRealTime entity) -> {
                ps.setString(1, entity.getLinkId());
                ps.setTimestamp(2, entity.getPrcnDt());
                ps.setString(3, entity.getTfvl());
                ps.setInt(4, entity.getSpedAvg());
                ps.setInt(5, entity.getOcpyRate());
                ps.setInt(6, entity.getTrvlHh());
            }
        );
    }
}
