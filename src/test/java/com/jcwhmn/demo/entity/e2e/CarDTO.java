package com.jcwhmn.demo.entity.e2e;

import com.jcwhmn.annotations.FieldMapping;
import com.jcwhmn.annotations.MapperAuto;

@MapperAuto(sourceEntity = Car.class)
public class CarDTO {
    private Long id;
    private String brand;
    private String model;
    @FieldMapping(source = "driver.name")
    private String driverName;
    @FieldMapping(source = "driver.licenseNumber")
    private String driverLicense;
    @FieldMapping(source = "driver.phone")
    private String driverPhone;
    private String registrationNumber;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public String getDriverLicense() { return driverLicense; }
    public void setDriverLicense(String driverLicense) { this.driverLicense = driverLicense; }
    public String getDriverPhone() { return driverPhone; }
    public void setDriverPhone(String driverPhone) { this.driverPhone = driverPhone; }
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
}