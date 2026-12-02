package model;

import java.util.List;
import java.util.ArrayList;

public class ProductServiceImpl implements ProductService {
    private List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Them san pham thanh cong!");
    }

    @Override
    public Product findById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }

        throw new RuntimeException("Khong tim thay san pham!");
    }

    @Override
    public void printProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sach san pham rong!");
            return;
        }

        for (Product p : products) {
            System.out.println(p);
        }
    }
}