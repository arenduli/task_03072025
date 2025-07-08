package hr.java.spring.boot.task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class HardwareDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String code;

    @NotNull
    @Positive
    private Double price;

    public HardwareDTO(String name, String code, Double price) {
        this.name = name;
        this.code = code;
        this.price = price;
    }

}

