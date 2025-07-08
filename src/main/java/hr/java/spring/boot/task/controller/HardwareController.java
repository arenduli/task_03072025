package hr.java.spring.boot.task.controller;

import hr.java.spring.boot.task.domain.Hardware;
import hr.java.spring.boot.task.dto.HardwareDTO;
import hr.java.spring.boot.task.service.HardwareService;
import hr.java.spring.boot.task.service.HardwareServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hardware")
public class HardwareController {

    private final HardwareService hardwareService;
    private HardwareServiceImpl service;

    public HardwareController(HardwareService hardwareService) {
        this.hardwareService = hardwareService;
    }

    @GetMapping
    public List<HardwareDTO> getAllHardware() {
        return hardwareService.getAllHardware();
    }

    @GetMapping("/{code}")
    public ResponseEntity<HardwareDTO> getHardwareByCode(@PathVariable String code) {
        return ResponseEntity.ok(hardwareService.getHardwareByCode(code));
    }

    @PostMapping
    public ResponseEntity<Void> addHardware(@Valid @RequestBody HardwareDTO hardware) {
        service.addHardware(hardware);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{code}")
    public ResponseEntity<Void> updateHardware(@PathVariable String code, @Valid @RequestBody HardwareDTO updatedHardware) {
        service.updateHardware(code, updatedHardware);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteHardware(@PathVariable String code) {
        service.deleteHardware(code);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
