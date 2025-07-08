package hr.java.spring.boot.task.service;

import hr.java.spring.boot.task.dto.HardwareDTO;
import hr.java.spring.boot.task.repository.HardwareRepository;
import hr.java.spring.boot.task.repository.HardwareRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HardwareServiceImpl implements HardwareService {

    private final HardwareRepository hardwareRepository;
    private HardwareRepositoryImpl repository;

    public HardwareServiceImpl(HardwareRepository hardwareRepository) {
        this.hardwareRepository = hardwareRepository;
    }

    @Override
    public List<HardwareDTO> getAllHardware() {
        return repository.findAll();
    }

    @Override
    public HardwareDTO getHardwareByCode(String code) {
        return hardwareRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Hardware not found with code: " + code));
    }

    public void addHardware(HardwareDTO hardware) {
        repository.save(hardware);
    }

    public void updateHardware(String code, HardwareDTO updatedHardware) {
        repository.update(code, updatedHardware);
    }

    public void deleteHardware(String code) {
        repository.deleteByCode(code);
    }
}
