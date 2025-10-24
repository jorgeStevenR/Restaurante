import model.Employee;
import model.Menu;
import model.MenuItem;
import model.Order;
import model.OrderItem;
import model.OrderSataus;
import model.Restaurant;
import model.Table;

public class RestaurantApp {
    public static void main(String[] args) throws Exception {

        // ===== Crear restaurante =====
        Restaurant restaurant = crearRestauranteDemo();

        // ===== Mostrar menú =====
        System.out.println("=== MENÚ DEL RESTAURANTE ===");
        restaurant.displayMenu();

        // ===== Buscar mesa disponible =====
        Table mesa1 = restaurant.findtTable(1);
        System.out.printf("%nMesa seleccionada: #%d (Capacidad: %d)%n", mesa1.getTableNumber(), mesa1.getCapacity());

        // ===== Crear un pedido para esa mesa =====
        Order pedido1 = new Order(5, mesa1); // hasta 5 ítems
        mesa1.assignOrder(pedido1);

        // ===== Agregar productos al pedido =====
        MenuItem hamburguesa = restaurant.getMenu().findItem("Hamburguesa");
        MenuItem pizza = restaurant.getMenu().findItem("Pizza");

        pedido1.addItem(new OrderItem(2, pedido1, hamburguesa)); // 2 hamburguesas
        pedido1.addItem(new OrderItem(1, pedido1, pizza));       // 1 pizza

        // ===== Mostrar detalles del pedido =====
        System.out.println("\n=== DETALLES DEL PEDIDO ===");
        pedido1.displayDetails();

        // ===== Calcular total =====
        double total = pedido1.calculateTotal();
        System.out.printf("%nTOTAL A PAGAR: $%,.2f%n", total);

        // ===== Cambiar estado del pedido =====
        pedido1.setStatus(OrderSataus.IN_PROGRESS);
        System.out.println("Estado actualizado a: " + pedido1.getStatus());

        pedido1.setStatus(OrderSataus.DELIVERED);
        System.out.println("Pedido entregado. Estado final: " + pedido1.getStatus());
    }

    private static Restaurant crearRestauranteDemo() {
        // Crear objetos iniciales
        Restaurant restaurant = new Restaurant(
                "El Buen Sabor",
                "Av. Principal 123, Villavicencio",
                new Table[3],
                null,
                new Employee[2]
        );

        // Crear mesas
        restaurant.getTables()[0] = new Table(1, 4, restaurant);
        restaurant.getTables()[1] = new Table(2, 2, restaurant);
        restaurant.getTables()[2] = new Table(3, 6, restaurant);

        // Crear menú e ítems
        MenuItem[] items = {
                new MenuItem(null, "Hamburguesa", 18000.0),
                new MenuItem(null, "Pizza", 25000.0),
                new MenuItem(null, "Ensalada", 12000.0),
                new MenuItem(null, "Jugo Natural", 6000.0)
        };
        Menu menu = new Menu("Menú Principal", restaurant, items);
        restaurant = new Restaurant(restaurant.getName(), restaurant.getAddress(), restaurant.getTables(), menu, restaurant.getEmployees());

        // Crear empleados
        restaurant.getEmployees()[0] = new Employee("Laura", restaurant);
        restaurant.getEmployees()[1] = new Employee("Andrés", restaurant);

        return restaurant;
    }
}
