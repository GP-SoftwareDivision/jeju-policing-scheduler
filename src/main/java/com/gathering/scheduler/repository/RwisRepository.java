package com.gathering.scheduler.repository;

import com.gathering.scheduler.entity.RwisEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface RwisRepository extends JpaRepository<RwisEntity, Long> {
}
