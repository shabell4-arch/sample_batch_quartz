# AI Batch Demon

**AI Batch Demon** 은 Quartz를 이용한 배치 스케줄 관리 및 배치를 실행하는 프로그램입니다.

## 목표

"배치 스케줄러 테스트"라는 System Log만 출력하는 SampleBatchJob을 구현합니다.
properties 파일에는 Job과 스케줄을 등록합니다.
SampleBatchJob은 properties 파일에 Job으로 등록하고 Quartz 스케줄러는 properties 파일에 등록된 Job과 스케줄을 읽어와서 실행합니다.

## 구성
### 기술환경
* Java 11
* Spring Boot 2.7.5
* Quartz 2.3.2
* Logback 1.2.3
* gradle 7.5.1


### 파일구조   
MVCS 구조로 구성되었습니다.
