package com.gathering.scheduler.web;

import com.gathering.scheduler.entity.*;
import com.gathering.scheduler.service.CallService;
import com.gathering.scheduler.service.ScheduleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class Schedule {
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CallService callService;

    @Autowired
    private ScheduleService scheduleService;


    /**
     * 교통정보 1시간 통계 : info_traffic_hourly_stat - 1시간 주기
     * 1시간 전 데이터 호출
     *
     * @throws Exception
     */
    @Scheduled(cron = "#{@environment.getProperty('scheduler.cron.traffic.hourly')}")
    public void trafficHourlyStatistics() throws Exception {
        DateTimeFormatter hourlyFormat = DateTimeFormatter.ofPattern("yyyyMMddHH");
        LocalDateTime statDt = LocalDateTime.now(ZoneId.of("Asia/Seoul")).minusHours(1);

        List<TrafficHourlyEntity> list = callService.callTrafficHourlyStat(statDt.format(hourlyFormat));
        if (!list.isEmpty()) {
            scheduleService.saveTrafficHourlyStat(list);
            LOGGER.info(String.format("[info_traffic_hourly_stat] %d건 SAVE", list.size()));
        } else {
            LOGGER.info("[info_traffic_hourly_stat] SAVE FAIL");
        }
    }


    /**
     * 노면기상정보 상세 : 1분마다 호출
     * 테이블 : info_rwis
     *
     * @throws Exception
     */
    @Scheduled(cron = "#{@environment.getProperty('scheduler.cron.rwis')}")
    public void roadWeatherInformation() throws Exception {
        List<RwisEntity> list = callService.callRoadWeatherInfo();
        if (!list.isEmpty()) {
            scheduleService.saveRoadWeatherInfo(list);
            LOGGER.info(String.format("[info_rwis] %d건 SAVE", list.size()));
        } else {
            LOGGER.info("[info_rwis] SAVE FAIL");
        }
    }


    /**
     * 위치기반 교통정보(VVMS) 상세 : 1일 1회
     * 테이블 : info_vvms
     * (Variable Vehicle Message Sign)
     *
     * @throws Exception
     */
    @Scheduled(cron = "#{@environment.getProperty('scheduler.cron.vvms')}")
    public void locationBasedVVMS() throws Exception {
        List<VvmsEntity> list = callService.callLocationBasedVVMS();
        if (!list.isEmpty()) {
            scheduleService.saveLocationBasedVVMS(list);
            LOGGER.info(String.format("[info_vvms] %d건 SAVE", list.size()));
        } else {
            LOGGER.info("[info_vvms] SAVE FAIL");
        }
    }


    /**
     * 도로위험정보 : 1일 1회
     * 테이블 : info_road_event
     *
     * @throws Exception
     */
    @Scheduled(cron = "#{@environment.getProperty('scheduler.cron.road.event')}")
    public void roadEventInfo() throws Exception {
        LOGGER.info("ROAD EVENT - 도로위험정보 스케줄링 시작");
        List<RoadEventEntity> list = callService.callRoadEventInfo();
        if (!list.isEmpty()) {
            scheduleService.saveRoadEvent(list);
            LOGGER.info(String.format("[info_road_event] %d건 SAVE", list.size()));
        } else {
            LOGGER.info("[info_road_event] SAVE FAIL");
        }
    }

    /**
     * 교통정보 1시간 통계 : info_traffic_realtime_stat 5분 주기
     *
     * @throws Exception
     */
    @Scheduled(cron = "#{@environment.getProperty('scheduler.cron.traffic.realtime')}")
    public void callTrafficRealTime() throws Exception {

        List<TrafficRealTime> list = callService.callTrafficRealTime();
        if (!list.isEmpty()) {
            scheduleService.saveTrafficRealtime(list);
            LOGGER.info(String.format("[info_realtime_traffic] %d건 SAVE", list.size()));
        } else {
            LOGGER.info("[info_realtime_traffic] SAVE FAIL");
        }
    }

}
