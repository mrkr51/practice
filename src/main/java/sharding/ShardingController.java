package sharding;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/shards")
public class ShardingController {

    private final ShardingRepository repository;

    public ShardingController(ShardingRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/{objectId}")
    public String addShardIndex(@PathVariable Long objectId, @RequestParam Integer index) {
        if (repository.existsById(objectId)) {
            return "Ошибка: Объект с ID " + objectId + " уже существует!";
        }
        repository.save(new ShardingData(objectId, index));
        return "Успех: Добавлен индекс " + index + " для объекта " + objectId;
    }

    @PutMapping("/{objectId}")
    public String updateShardIndex(@PathVariable Long objectId, @RequestParam Integer index) {
        Optional<ShardingData> data = repository.findById(objectId);
        if (data.isPresent()) {
            ShardingData existing = data.get();
            existing.setShardIndex(index);
            repository.save(existing);
            return "Успех: Индекс изменен на " + index + " для объекта " + objectId;
        }
        return "Ошибка: Объект не найден!";
    }

    @GetMapping("/{objectId}")
    public String getShardIndex(@PathVariable Long objectId) {
        Optional<ShardingData> data = repository.findById(objectId);
        if (data.isPresent()) {
            return "Индекс объекта " + objectId + " = " + data.get().getShardIndex();
        }
        return "Ошибка: Объект не найден!";
    }
}