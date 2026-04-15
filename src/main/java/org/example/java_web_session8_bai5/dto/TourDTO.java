package org.example.java_web_session8_bai5.dto;

import jakarta.validation.constraints.*;
import org.example.java_web_session8_bai5.validation.ValidDate;
import org.example.java_web_session8_bai5.validation.ValidPrice;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@ValidPrice
@ValidDate
public class TourDTO {

    @NotBlank(message = "Mã tour không được để trống")
    private String tourCode;

    //Đảm bảo giá trị phải > 0
    @Positive(message = "Giá người lớn phải > 0")
    private Double adultPrice;

    @Positive(message = "Giá trẻ em phải > 0")
    private Double childPrice;

    @FutureOrPresent(message = "Ngày khởi hành phải từ hôm nay")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public TourDTO() {
    }

    public TourDTO(String tourCode, Double adultPrice, Double childPrice, LocalDate startDate, LocalDate endDate) {
        this.tourCode = tourCode;
        this.adultPrice = adultPrice;
        this.childPrice = childPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Double getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Double adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Double childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
