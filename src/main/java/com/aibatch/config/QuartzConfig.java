package com.aibatch.config;

import org.quartz.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableConfigurationProperties(QuartzConfig.JobProperties.class)
public class QuartzConfig implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(QuartzConfig.class);

    @Autowired
    private Scheduler scheduler;

    @Autowired
    private JobProperties jobProperties;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("Scheduling jobs from properties...");
        if (jobProperties.getDefinitions() == null || jobProperties.getDefinitions().isEmpty()) {
            log.warn("No job definitions found.");
            return;
        }

        jobProperties.getDefinitions().forEach((key, jobConfig) -> {
            try {
                log.info("Registering Job: {} ({}) with cron: {}", jobConfig.getName(), jobConfig.getJobClass(), jobConfig.getCron());
                
                @SuppressWarnings("unchecked")
                Class<? extends Job> jobClass = (Class<? extends Job>) Class.forName(jobConfig.getJobClass());

                JobDetail jobDetail = JobBuilder.newJob(jobClass)
                        .withIdentity(jobConfig.getName(), "DEFAULT")
                        .build();

                CronTrigger trigger = TriggerBuilder.newTrigger()
                        .withIdentity(jobConfig.getName() + "Trigger", "DEFAULT")
                        .withSchedule(CronScheduleBuilder.cronSchedule(jobConfig.getCron()))
                        .build();
                
                if (scheduler.checkExists(jobDetail.getKey())) {
                     log.info("Job {} already exists. Updates may require different handling.", jobConfig.getName());
                } else {
                     scheduler.scheduleJob(jobDetail, trigger);
                }

            } catch (ClassNotFoundException e) {
                log.error("Job class not found: {}", jobConfig.getJobClass(), e);
            } catch (SchedulerException e) {
                log.error("Error scheduling job: {}", jobConfig.getName(), e);
            } catch (Exception e) {
                 log.error("Unexpected error scheduling job: {}", jobConfig.getName(), e);
            }
        });
    }

    @ConfigurationProperties(prefix = "job")
    public static class JobProperties {
        private Map<String, JobConfig> definitions = new HashMap<>(); 
        
        public Map<String, JobConfig> getDefinitions() {
             return definitions;
        }
        
        public void setDefinitions(Map<String, JobConfig> definitions) {
            this.definitions = definitions;
        }
    }

    public static class JobConfig {
        private String name;
        private String cron;
        private String jobClass; 
        
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCron() {
            return cron;
        }

        public void setCron(String cron) {
            this.cron = cron;
        }

        public String getJobClass() {
            return jobClass;
        }

        public void setJobClass(String jobClass) {
            this.jobClass = jobClass;
        }
    }
}
