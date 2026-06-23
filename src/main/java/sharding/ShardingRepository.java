package sharding;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShardingRepository extends JpaRepository<ShardingData, Long> {
}