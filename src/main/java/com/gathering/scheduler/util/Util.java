package com.gathering.scheduler.util;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Util {

//    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmSS");
//
//    public static LocalDateTime getLocalDateTime(String date) {
//        return LocalDateTime.parse(date, FORMATTER);
//    }

    public static Timestamp strToTimeStamp(Object value) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        LocalDateTime localDateTime = LocalDateTime.parse(value.toString(), formatter);
        return Timestamp.valueOf(localDateTime);
    }

    public static int strToInt(Object obj) {
        String value = obj.toString();
        return Integer.parseInt(value);
    }

    public static Double strToDouble(Object obj) {
        String value = obj.toString();
        return Double.parseDouble(value);
    }
}
