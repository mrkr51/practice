package sharding;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sharding_records")
public class ShardingData {

    @Id
    private Long objectId;

    private Integer shardIndex;

    public ShardingData() {
    }

    public ShardingData(Long objectId, Integer shardIndex) {
        this.objectId = objectId;
        this.shardIndex = shardIndex;
    }

    public Long getObjectId() {
        return objectId;
    }

    public void setObjectId(Long objectId) {
        this.objectId = objectId;
    }

    public Integer getShardIndex() {
        return shardIndex;
    }

    public void setShardIndex(Integer shardIndex) {
        this.shardIndex = shardIndex;
    }
}
