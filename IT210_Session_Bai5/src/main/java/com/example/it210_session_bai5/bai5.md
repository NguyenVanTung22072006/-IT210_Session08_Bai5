# Bài 5 – Travel Booking

## 1. Thiết kế & Logic

### Annotation sử dụng

1. tourCode
- @NotBlank
- @Pattern (regex: ^(VN|INT)_\d{5}$)

2. Giá tiền
- @Min(1) cho adultPrice, childPrice
- Custom Class-level: @ValidPrice (child <= adult)

3. Ngày
- @FutureOrPresent cho startDate
- Custom Class-level: @ValidDateRange (endDate > startDate)

---

### Flow xử lý

User submit form  
→ Controller nhận DTO (@Valid)  
→ Bean Validation chạy  
→ Nếu lỗi:
→ BindingResult.hasErrors() = true  
→ return lại form (giữ dữ liệu + hiển thị lỗi)  
→ Nếu đúng:
→ lưu DB → redirect success
