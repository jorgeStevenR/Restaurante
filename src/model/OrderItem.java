package model;

public class OrderItem {
    private Integer quantity;
    private Order order;
    private MenuItem item;

    public OrderItem(Order order, MenuItem item) {
        this(1, order, item);
    }

    public OrderItem(Integer quantity, Order order, MenuItem item) {
        this.quantity = quantity;
        this.order = order;
        this.item = item;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Double calcularSubtotal(){
        return item.getPrecio()*quantity;
    }

    public MenuItem getItem() {
        return item;
    }
    
}
