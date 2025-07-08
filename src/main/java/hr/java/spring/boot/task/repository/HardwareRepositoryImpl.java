package hr.java.spring.boot.task.repository;

import hr.java.spring.boot.task.dto.HardwareDTO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class HardwareRepositoryImpl {

    private final List<HardwareDTO> hardwareList = new ArrayList<>();

    public List<HardwareDTO> findAll() {
        return new ArrayList<>(hardwareList);
    }

    public Optional<HardwareDTO> findByCode(String code) {
        return hardwareList.stream()
                .filter(hardware -> hardware.getCode().equalsIgnoreCase(code))
                .findFirst();
    }

    public void save(HardwareDTO hardware) {
        hardwareList.add(hardware);
    }

    public void update(String code, HardwareDTO updatedHardware) {
        findByCode(code).ifPresent(hardware -> {
            hardware.setName(updatedHardware.getName());
            hardware.setPrice(updatedHardware.getPrice());
        });
    }

    public void deleteByCode(String code) {
        hardwareList.removeIf(hardware -> hardware.getCode().equalsIgnoreCase(code));
    }
}

