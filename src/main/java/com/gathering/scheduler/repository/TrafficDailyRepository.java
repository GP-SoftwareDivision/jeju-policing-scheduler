package com.gathering.scheduler.repository;

import com.gathering.scheduler.entity.TrafficDailyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrafficDailyRepository extends JpaRepository<TrafficDailyEntity, Long> {
}
