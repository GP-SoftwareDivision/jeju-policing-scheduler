package com.gathering.scheduler.service.impl;

import com.gathering.scheduler.entity.*;
import com.gathering.scheduler.repository.RwisRepository;
import com.gathering.scheduler.repository.BatchRepository;
import com.gathering.scheduler.service.CallService;
import com.gathering.scheduler.util.OpenApiClient;
import com.gathering.scheduler.util.Util;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("callApiService")
public class CallServiceImpl implements CallService {
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    private RestTemplate restTemplate = new RestTemplate();

    @Value("${jeju.cits}")
    private String CITS_SERVICE_KEY;

    @Value("${jeju.its}")
    private String ITS_SERVICE_KEY;

    private final OpenApiClient openApiClient;

    public CallServiceImpl(OpenApiClient openApiClient) {
        this.openApiClient = openApiClient;
    }

    @Override
    public List<TrafficHourlyEntity> callTrafficHourlyStat(String statDt) throws Exception {
        List<TrafficHourlyEntity> list = new ArrayList<>();
        String url = "http://api.jejuits.go.kr/api/getFrafficInfoHourlyStat" +
                "?code=" + ITS_SERVICE_KEY +
                "&statDt=" + statDt +
                "&type=L";

        try {
            JSONArray data = openApiClient.fetchDataFromOpenApi(url);
            if (data.size() > 1) {
                for (Object obj : data) {
                    JSONObject jobj = (JSONObject) obj;
                    TrafficHourlyEntity entity = new TrafficHourlyEntity();
                    entity.setLinkId(jobj.get("link_id").toString());
                    entity.setStatDt(Util.strToTimeStamp(jobj.get("stat_dt")));
                    entity.setTfvl(jobj.get("tfvl").toString());
                    entity.setSpedAvg(Util.strToInt(jobj.get("sped")));
                    entity.setOcpyRate(Util.strToInt(jobj.get("ocpy_rate")));
                    entity.setTrvlHh(Util.strToInt(jobj.get("trvl_hh")));
                    list.add(entity);
                }
            } else {
                LOGGER.info("no data");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
            return new ArrayList<>();
        }
        return list;
    }

    /**
     * 교통정보 일간 통계 - 수집 보류
     * @param statDt: yyyymmdd
     * @return
     * @throws Exception
     */
    @Override
    public List<TrafficDailyEntity> callTrafficDailyStat(String statDt) throws Exception {
        List<TrafficDailyEntity> list = new ArrayList<>();
        String url = "http://api.jejuits.go.kr/api/getFrafficInfodailyStat" +
                "?code=" + ITS_SERVICE_KEY +
                "&statDt=" + statDt +
                "&type=L";

        try {
            JSONArray data = openApiClient.fetchDataFromOpenApi(url);
            if (data.size() > 1) {
                for (Object obj : data) {
                    JSONObject jobj = (JSONObject) obj;
                    TrafficDailyEntity entity = new TrafficDailyEntity();
                    entity.setLinkId(jobj.get("link_id").toString());
                    entity.setStatDt(Util.strToTimeStamp(jobj.get("stat_dt")));
                    entity.setTfvl(jobj.get("tfvl").toString());
                    entity.setSpedAvg(Util.strToInt(jobj.get("sped")));
                    entity.setOcpyRate(Util.strToInt(jobj.get("ocpy_rate")));
                    entity.setTrvlHh(Util.strToInt(jobj.get("trvl_hh")));
                    list.add(entity);
                }
            } else {
                LOGGER.info("no data");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
            return new ArrayList<>();
        }
        return list;
    }

    /**
     * 실시간 교통정보 - 5분주기
     * @return
     * @throws Exception
     */
    @Override
    public List<TrafficRealTime> callTrafficRealTime() throws Exception {
        List<TrafficRealTime> list = new ArrayList<>();
        String url = "http://api.jejuits.go.kr/api/getFrafficInfo" +
                "?code="  + ITS_SERVICE_KEY +
                "&type=L";
        try {
            JSONArray data = openApiClient.fetchDataFromOpenApi(url);
            if (data.size() > 1) {
                for (Object obj : data) {
                    JSONObject jobj = (JSONObject) obj;
                    TrafficRealTime entity = new TrafficRealTime();
                    entity.setLinkId(jobj.get("link_id").toString());
                    entity.setPrcnDt(Util.strToTimeStamp(jobj.get("prcn_dt")));
                    entity.setTfvl(jobj.get("tfvl").toString());
                    entity.setSpedAvg(Util.strToInt(jobj.get("sped")));
                    entity.setOcpyRate(Util.strToInt(jobj.get("ocpy_rate")));
                    entity.setTrvlHh(Util.strToInt(jobj.get("trvl_hh")));
                    list.add(entity);
                }
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
            return new ArrayList<>();
        }
        return list;
    }

    @Override
    public List<RwisEntity> callRoadWeatherInfo() throws Exception {
        List<RwisEntity> list = new ArrayList<>();
        String url = "http://api.jejuits.go.kr/api/infoRwisList?code=" + CITS_SERVICE_KEY;
        try {
            JSONArray data = openApiClient.fetchDataFromOpenApi(url);
            if (data.size() > 0){
                for (Object obj : data) {
                    JSONObject jobj = (JSONObject) obj;
                    RwisEntity entity = new RwisEntity();

                    entity.setLatitude(jobj.get("latitude").toString());
                    entity.setLongitude(jobj.get("longitude").toString());
                    entity.setHeading(Util.strToDouble(jobj.get("heading")));
                    entity.setLinkId(jobj.get("link_id").toString());
                    entity.setVisibility(jobj.get("visibility").toString());
                    entity.setSnow(jobj.get("snow").toString());
                    entity.setRoadTemp(jobj.get("road_temp").toString());
                    entity.setWaterFilm(jobj.get("water_film").toString());
                    entity.setFriction(jobj.get("friction").toString());
                    entity.setCode(jobj.get("code").toString());

                    list.add(entity);
                }
            } else {
                LOGGER.info("no data");
                return new ArrayList<>();
            }

        } catch (Exception e) {
            LOGGER.error(e.getMessage());
            return new ArrayList<>();
        }
        return list;
    }


    @Override
    public List<VvmsEntity> callLocationBasedVVMS() throws Exception {
        List<VvmsEntity> list = new ArrayList<>();
        String url = "http://api.jejuits.go.kr/api/infoVvmsList?code=" + CITS_SERVICE_KEY;

        try {
            JSONArray data = openApiClient.fetchDataFromOpenApi(url);
            if (data.size() > 0) {
                for (Object obj : data) {
                    JSONObject jobj = (JSONObject) obj;
                    VvmsEntity entity = new VvmsEntity();
                    entity.setLatitude(jobj.get("latitude").toString());
                    entity.setLongitude(jobj.get("longitude").toString());
                    entity.setHeading(Util.strToDouble(jobj.get("heading")));
                    entity.setLinkId(jobj.get("link_id").toString());
                    entity.setBaseType(jobj.get("base_type").toString());
                    entity.setRoadType(Util.strToInt(jobj.get("road_type")));
                    entity.setLocationInfo(jobj.get("info").toString());
                    list.add(entity);
                }
            } else {
                LOGGER.info("no data");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
            return new ArrayList<>();
        }
        return list;
    }


    @Override
    public List<RoadEventEntity> callRoadEventInfo() throws Exception {
        List<RoadEventEntity> list = new ArrayList<>();
        String url = "http://api.jejuits.go.kr/api/infoRoadEventList?code=" + CITS_SERVICE_KEY;

        try {
            JSONArray data = openApiClient.fetchDataFromOpenApi(url);
            if (data.size() > 0) {
                for (Object obj : data) {
                    JSONObject jobj = (JSONObject) obj;
                    RoadEventEntity entity = new RoadEventEntity();

                    entity.setOcrrId(jobj.get("ocrr_id").toString());
                    entity.setLatitude(jobj.get("latitude").toString());
                    entity.setLongitude(jobj.get("longitude").toString());
                    entity.setHeading(Util.strToDouble(jobj.get("heading")));
                    entity.setLinkId(jobj.get("link_id").toString());
                    entity.setCode(jobj.get("code").toString());

                    list.add(entity);
                }
            } else {
                LOGGER.info("no data");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
            return new ArrayList<>();
        }
        return list;
    }


    /**
     * 도로통제정보 - 데이터 없음
     * @return
     * @throws Exception
     */
    @Override
    public List<RoadCloseEntity> callRoadCloseInfo() throws Exception {
        List<RoadCloseEntity> list = new ArrayList<>();
        String url = "http://api.jejuits.go.kr/api/infoRoadCloseList?code=" + CITS_SERVICE_KEY;

        try {
            JSONArray data = openApiClient.fetchDataFromOpenApi(url);
            if (data.size() > 0) {
                for (Object obj : data) {
                    JSONObject jobj = (JSONObject) obj;
                    RoadCloseEntity entity = new RoadCloseEntity();

                    entity.setOcrrId(jobj.get("ocrr_id").toString());
                    entity.setLatitude(jobj.get("latitude").toString());
                    entity.setLongitude(jobj.get("longitude").toString());
                    entity.setHeading(Util.strToDouble(jobj.get("heading")));
                    entity.setLinkId(jobj.get("link_id").toString());
                    entity.setWholeLane(Util.strToInt(jobj.get("whole_lane"))); // 전체 차선 수
                    entity.setBlockLane(jobj.get("block_lane").toString());     // 통제중인 차선 (HEX String)
                    entity.setMessage(jobj.get("text").toString());             // 표출 메시지

                    list.add(entity);
                }
            } else {
                LOGGER.info("no data");
                return new ArrayList<>();
            }

        } catch (Exception e) {
            LOGGER.error(e.getMessage());
            return new ArrayList<>();
        }
        return list;
    }
}
