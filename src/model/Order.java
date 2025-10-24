package model;

public class Order {
    private Integer orderNumber;
    private OrderSataus status;
    private OrderItem[] orderIteams;
    private Table table;

    public Order(Integer orderItemsSize,Table table){
        this.orderNumber = 1; // TODO: Calcular el siguente pedido
        this.status = OrderSataus.PENDING;
        this.table = table;
        this.orderIteams = new OrderItem[orderItemsSize];
    }

    public Integer getOrderNumber() {
        return orderNumber;
    }
    public OrderSataus getStatus() {
        return status;
    }
    public OrderItem[] getOrderIteams() {
        return orderIteams;
    }
 
    public Table getTable() {
        return table;
    }    

    public void setStatus(OrderSataus status) {
        this.status = status;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public void addItem(OrderItem item){
            for (int i = 0; i < orderIteams.length; i++) {
                if(orderIteams[i]==null){
                    orderIteams[i] = item;
                    return;
                }
            }
        System.err.println("La lista de items esta llena");
    }

    public Double calculateTotal(){
        Double total = 0d;

        for (int i = 0; i < orderIteams.length; i++) {
            if(orderIteams[i] != null){
                total += orderIteams[i].calcularSubtotal();
            }
            
        }
        return total;
    }

    public void displayDetails(){ 
        System.out.printf("Pedido No: %d %nEstado : %s%n",
                getOrderNumber(),getStatus());
        System.out.println("==== Productos del pedido ====");
        for (int i = 0; i < orderIteams.length; i++) {
            if(orderIteams[i] !=null){
                var item = orderIteams[i];
                System.out.printf("Nombre: %s, Cantidad:%d, Subtotal: $%,.2f",
                            item.getItem().getName(),
                            item.getQuantity(),
                            item.calcularSubtotal()
                );
            }
        }
    }




    
}
