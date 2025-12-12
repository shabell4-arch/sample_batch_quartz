package com.aibatch.job;


import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SampleBatchJob implements Job {
    
    // Using Logger explicitly since Lombok might not be fully configured in IDE environment, safe choice.
    private static final Logger log = LoggerFactory.getLogger(SampleBatchJob.class);

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        log.info("배치 스케줄러 테스트");
    }
}
