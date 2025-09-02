# 1
# 1. 빌드 단계
FROM openjdk:17-jdk-alpine AS builder

# 작업 디렉터리 설정
WORKDIR /app

# Gradle Wrapper 및 소스 코드 복사
COPY gradle /app/gradle
COPY gradlew /app/gradlew
COPY build.gradle /app/build.gradle
COPY settings.gradle /app/settings.gradle
COPY src /app/src

# Gradle Wrapper에 실행 권한 부여
RUN chmod +x ./gradlew

# JAR 파일 빌드
RUN ./gradlew clean build --no-daemon

# JAR 파일이 잘 생성되었는지 확인
RUN ls -l /app/build/libs/


# 2. 실행 단계
FROM openjdk:17-jdk-slim

# 작업 디렉터리 설정
WORKDIR /app

# 설정 파일 복사 (필요한 경우)
COPY src/main/resources/application.properties /app/config/

# 빌드 단계에서 생성한 JAR 파일 복사
COPY --from=builder /app/build/libs/scheduler-0.0.1-SNAPSHOT.jar /app/app.jar

RUN chmod +x /app/app.jar

# 타임존 설정
ENV TZ=Asia/Seoul
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
