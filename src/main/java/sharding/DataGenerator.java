package sharding;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DataGenerator implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;
    private final ShardingRepository repository;

    public DataGenerator(JdbcTemplate jdbcTemplate, ShardingRepository repository) {
        this.jdbcTemplate = jdbcTemplate;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        long count = repository.count();

        if (count < 5_000_000) {
            System.out.println("ВНИМАНИЕ: Начинаю генерацию 5 млн записей. Подожди пару секунд...");

            String sql = "INSERT INTO sharding_records (object_id, shard_index) " +
                    "SELECT x, CAST(floor(random() * 100 + 1) AS integer) " +
                    "FROM generate_series(1, 5000000) AS x " +
                    "ON CONFLICT (object_id) DO NOTHING";

            jdbcTemplate.execute(sql);

            System.out.println("УСПЕХ: 5 миллионов записей создано!");
        } else {
            System.out.println("БД уже заполнена (" + count + " записей), генерация не требуется.");
        }
    }
}