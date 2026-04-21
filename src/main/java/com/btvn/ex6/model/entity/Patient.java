package com.btvn.ex6.model.entity;

import com.btvn.ex6.validator.IValidIdPatient;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Patient {
    @NotBlank(message = "Mã bệnh nhân không để trống!")
    @IValidIdPatient
    private String id;

    @NotBlank(message = "Tên không để trống!")
    @Size(min = 5, max = 50, message = "Tên tu 5 - 50 kí tự! ")
    private String fullname;

    @NotNull(message = "Ngày sinh không để trống!")
    @Past(message = "Ngày sinh phải là ngày quá khứ!")
    private LocalDate dob;

    @NotBlank(message = "SĐT không để trống!")
    @Pattern(regexp = "^0[13579][0-9]{8}$")
    private String phone;

    @NotBlank(message = "Địa chỉ không để trống!")
    private String address;

    @NotBlank(message = "Triệu chứng không để trống!")
    private String symptom;

    @NotNull(message = "Ngày nhập viện không để trống!")
    private LocalDate dateOfAdmission;

}
