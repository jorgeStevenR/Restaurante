package model;

public class Table {
    private Restaurant restaurant;
    private Order currentOrder;
    private Integer tableNumber;
    private Integer capacity;
    private Boolean occuped;

    public Table(Integer tableNumer,Integer capacity,Restaurant restaurant){
        this.tableNumber = tableNumer;
        this.capacity = capacity;
        this.restaurant = restaurant;
        this.occuped = false;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public Integer getTableNumber() {
        return tableNumber;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Boolean istOccuped() {
        return occuped;
    }

    public void setOccuped(Boolean occuped) {
        this.occuped = occuped;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void assignOrder(Order order){
        this.currentOrder = order;
        this.occuped = true;
    }

    public void clearTable(){
        this.currentOrder = null;
        this.occuped = false;
    }

    


}
