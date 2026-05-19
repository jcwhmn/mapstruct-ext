package com.jcwhmn.demo.entity.e2e;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Date;

public class Order {
    private Long id;
    private String orderNumber;
    private LocalDateTime createTime;
    private LocalDate shipDate;
    private Date paymentTime;
    private java.sql.Timestamp deliveryTime;
    private String status;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDate getShipDate() { return shipDate; }
    public void setShipDate(LocalDate shipDate) { this.shipDate = shipDate; }
    public Date getPaymentTime() { return paymentTime; }
    public void setPaymentTime(Date paymentTime) { this.paymentTime = paymentTime; }
    public java.sql.Timestamp getDeliveryTime() { return deliveryTime; }
    public void setDeliveryTime(java.sql.Timestamp deliveryTime) { this.deliveryTime = deliveryTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}