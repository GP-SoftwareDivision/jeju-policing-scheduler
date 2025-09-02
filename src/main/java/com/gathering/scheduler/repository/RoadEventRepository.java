package com.gathering.scheduler.repository;

import com.gathering.scheduler.entity.RoadEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoadEventRepository extends JpaRepository<RoadEventEntity, Long> {
}
