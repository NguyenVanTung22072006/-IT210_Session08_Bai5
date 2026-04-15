package com.example.it210_session_bai5.dto;

import com.example.it210_session_bai5.validation.ValidDateRange;
import com.example.it210_session_bai5.validation.ValidPrice;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@ValidPrice
@ValidDateRange
public class TourDto {
    @NotBlank(message = "Mã tour không được để trống")
    @Pattern(regexp = "^(VN|INT)_\\d{5}$", message = "Sai format mã tour")
    private String tourCode;
    @Min(value = 1, message = "Giá phải > 0")
    private double adultPrice;
    @Min(value = 1, message = "Giá phải > 0")
    private double childPrice;
    @FutureOrPresent(message = "Ngày phải từ hôm nay")
    private LocalDate startDate;
    private LocalDate endDate;
    public String getTourCode() { return tourCode; }
    public void setTourCode(String tourCode) { this.tourCode = tourCode; }
    public double getAdultPrice() { return adultPrice; }
    public void setAdultPrice(double adultPrice) { this.adultPrice = adultPrice; }
    public double getChildPrice() { return childPrice; }
    public void setChildPrice(double childPrice) { this.childPrice = childPrice; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}