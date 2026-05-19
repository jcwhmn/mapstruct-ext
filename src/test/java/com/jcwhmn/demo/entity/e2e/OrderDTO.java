package com.jcwhmn.demo.entity.e2e;

import com.jcwhmn.annotations.MapperAuto;

@MapperAuto(sourceEntity = Order.class)
public class OrderDTO {
    private Long id;
    private String orderNumber;
    private String createTimeStr;
    private String shipDateStr;
    private String paymentTimeStr;
    private String deliveryTimeStr;
    private String status;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public String getCreateTimeStr() { return createTimeStr; }
    public void setCreateTimeStr(String createTimeStr) { this.createTimeStr = createTimeStr; }
    public String getShipDateStr() { return shipDateStr; }
    public void setShipDateStr(String shipDateStr) { this.shipDateStr = shipDateStr; }
    public String getPaymentTimeStr() { return paymentTimeStr; }
    public void setPaymentTimeStr(String paymentTimeStr) { this.paymentTimeStr = paymentTimeStr; }
    public String getDeliveryTimeStr() { return deliveryTimeStr; }
    public void setDeliveryTimeStr(String deliveryTimeStr) { this.deliveryTimeStr = deliveryTimeStr; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}