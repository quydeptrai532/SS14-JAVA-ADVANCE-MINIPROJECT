package entity;

public class OrderDetail {
    private int orderId;
    private int productId;

    public OrderDetail(int orderId, int productId) {
        this.orderId = orderId;
        this.productId = productId;
    }
}