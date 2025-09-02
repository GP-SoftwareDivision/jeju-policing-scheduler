package com.gathering.scheduler.service.impl;

import com.gathering.scheduler.entity.*;
import com.gathering.scheduler.repository.*;
import com.gathering.scheduler.service.ScheduleService;
import org.json.simple.JSONArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("scheduleService")
public class ScheduleServiceImpl implements ScheduleService {

    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private BatchRepository batchRepository;

    @Autowired
    private TrafficDailyRepository trafficDailyRepository;

    @Autowired
    private RwisRepository rwisRepository;

    @Autowired
    private VvmsRepository vvmsRepository;

    @Autowired
    private RoadEventRepository roadEventRepository;


    @Override
    public void saveTrafficHourlyStat(List<TrafficHourlyEntity> list) {
        batchRepository.saveTrafficHourlyStat(list);
    }

    @Override
    public void saveTrafficDailyStat(List<TrafficDailyEntity> list) {
        trafficDailyRepository.saveAll(list);
    }

    @Override
    public void saveTrafficRealtime(List<TrafficRealTime> list) {
        batchRepository.saveTrafficRealtime(list);
    }

    @Override
    public void saveRoadWeatherInfo(List<RwisEntity> list) {
        rwisRepository.saveAll(list);
    }

    @Override
    public void saveLocationBasedVVMS(List<VvmsEntity> list) {
        vvmsRepository.saveAll(list);
    }

    @Override
    public void saveRoadEvent(List<RoadEventEntity> list) {
        roadEventRepository.saveAll(list);
    }
}
