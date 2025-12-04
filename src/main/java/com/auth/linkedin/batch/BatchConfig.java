package com.auth.linkedin.batch;

import com.auth.linkedin.model.Recommendation;
import com.auth.linkedin.model.User;
import com.auth.linkedin.repository.RecommendationRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.List;

@Configuration
public class BatchConfig {

    @Bean
    public JdbcCursorItemReader<User> reader(DataSource dataSource) {
        return new JdbcCursorItemReaderBuilder<User>()
                .name("userReader")
                .dataSource(dataSource)
                .sql("SELECT id, name FROM users")
                .rowMapper(new BeanPropertyRowMapper<>(User.class))
                .build();
    }

    @Bean
    public ItemWriter<List<Recommendation>> writer(RecommendationRepository repository) {
        return chunkOfLists -> {
            for (List<Recommendation> list : chunkOfLists) {
                repository.saveAll(list);
            }
        };
    }

    @Bean
    public Step step1(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager,
                      JdbcCursorItemReader<User> reader,
                      RecomendacaoProcessor processor,
                      ItemWriter<List<Recommendation>> writer) {
        return new StepBuilder("step-graph-analysis", jobRepository)
                .<User, List<Recommendation>>chunk(10, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job linkedinJob(JobRepository jobRepository, Step step1) {
        return new JobBuilder("job-linkedin-recommendations", jobRepository)
                .start(step1)
                .build();
    }
}