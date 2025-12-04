package com.auth.linkedin.batch;

import com.auth.linkedin.model.Recommendation;
import com.auth.linkedin.model.User;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RecomendacaoProcessor implements ItemProcessor<User, List<Recommendation>> {

    private final JdbcTemplate jdbcTemplate;

    public RecomendacaoProcessor(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Recommendation> process(User user) throws Exception {
        String sql = """
            SELECT c2.friend_id as suggested, COUNT(c2.friend_id) as mutuals
            FROM connections c1
            JOIN connections c2 ON c1.friend_id = c2.user_id
            WHERE c1.user_id = ? 
            AND c2.friend_id != ?
            AND c2.friend_id NOT IN (SELECT friend_id FROM connections WHERE user_id = ?)
            GROUP BY c2.friend_id
            ORDER BY mutuals DESC
            LIMIT 5
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Recommendation(
                user.getId(),
                rs.getLong("suggested"),
                rs.getInt("mutuals")
        ), user.getId(), user.getId(), user.getId());
    }
}