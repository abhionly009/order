package com.agh.order.model;

public class OrderCreatedEvent {

    private Long orderId;
    private Long productId;
    private Long userId;
    private int quantity;
    private double price;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String type;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    private OrderCreatedEvent(Builder builder) {
        this.productId = builder.productId;
        this.userId = builder.userId;
        this.quantity = builder.quantity;
        this.orderId = builder.orderId;
        this.type = builder.type;
        this.price = builder.price;
    }

    // Static builder method
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private Long productId;
        private Long userId;
        private int quantity;
        private Long orderId;
        private String type;
        private double price;

        public Builder productId(Long productId) {
            this.productId = productId;
            return this;
        }

        public Builder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder orderId(Long orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public OrderCreatedEvent build() {
            return new OrderCreatedEvent(this);
        }
    }

    public OrderCreatedEvent() {
    }
}
