package model;

public record Product(int id, String name, double price) {
    public Product {
        if (id <= 0 || name == null || name.isBlank() || !Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Invalid product");
        }
    }
}
