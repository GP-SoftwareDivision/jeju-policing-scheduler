package com.gathering.scheduler.service;

import com.gathering.scheduler.entity.*;
import org.json.simple.JSONArray;

import java.util.List;

public interface ScheduleService {
    void saveTrafficHourlyStat(List<TrafficHourlyEntity> list);
    void saveTrafficDailyStat(List<TrafficDailyEntity> list);
    void saveTrafficRealtime(List<TrafficRealTime> list);
    void saveRoadWeatherInfo(List<RwisEntity> list);
    void saveLocationBasedVVMS(List<VvmsEntity> list);
    void saveRoadEvent(List<RoadEventEntity> list);
}
