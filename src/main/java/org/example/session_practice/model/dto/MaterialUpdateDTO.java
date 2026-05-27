package org.example.session_practice.model.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.example.session_practice.model.constant.Status;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class MaterialUpdateDTO {
    @NotBlank(message = "tên sản phẩm không được để trống")
    private String name ;
    @NotBlank(message = "tên danh muc không được để trống")
    private String category ;
    @NotNull(message = "số lươợng không được để trống")
    @Min(value = 0 , message = "số lượng nhỏ nhất là 0")
    private int quantity ;
    @NotNull(message = "trang thái không được để trống")
    private Status status ;
}
