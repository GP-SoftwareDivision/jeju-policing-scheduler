package com.gathering.scheduler.service;

import com.gathering.scheduler.entity.*;
import org.json.simple.JSONArray;

import java.util.List;

public interface CallService {

    List<TrafficHourlyEntity> callTrafficHourlyStat(String statDt) throws Exception;

    List<TrafficDailyEntity> callTrafficDailyStat(String statDt) throws Exception;

    List<TrafficRealTime> callTrafficRealTime() throws Exception;

    List<RwisEntity> callRoadWeatherInfo() throws Exception;

    List<VvmsEntity> callLocationBasedVVMS() throws Exception;

    List<RoadEventEntity> callRoadEventInfo() throws Exception;

    List<RoadCloseEntity> callRoadCloseInfo() throws Exception;
}
