package model;

public class MenuItem {
    private String name;
    private Double price;
    private Menu menu;

    public MenuItem(Menu menu,String name, Double price) {
        this.menu = menu;
        this.name = name;
        this.price = price;
        
    }

    public String getName() {
        return name;
    }
    public Double getPrecio() {
        return price;
    }
    public Menu getMenu() {
        return menu;
    }

    public void setPrecio(Double precio) {
        this.price = precio;
    }
    
    @Override
    public String toString() {
        return String.format("%s: \t$%,.2f",name,price);
    }
    


    
}
