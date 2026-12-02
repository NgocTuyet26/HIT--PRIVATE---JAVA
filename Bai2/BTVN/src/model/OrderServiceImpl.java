package model;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private List<Order> orders = new ArrayList<>();
    private Scanner sc;

    public OrderServiceImpl(Scanner sc) {
        this.sc = sc;
    }
    public List<Order> getOrders() {
        return orders;
    }

    @Override
    public void addOrder(Order order) {
        orders.add(order);
        System.out.println("Them don hang thanh cong!");
    }

    @Override
    public void printOrders() {
        if (orders.isEmpty()) {
            System.out.println("Danh sach don hang rong!");
            return;
        }

        for (Order o : orders) {
            System.out.println("Ma don hang: " + o.getId());
            System.out.println("Khach hang: " + o.getCustomer().getName());
            System.out.println("So dien thoai: " + o.getCustomer().getPhone());
            System.out.println("Trang thai: " + o.getStatus());
            System.out.println("Tong tien: " + o.getTotal());
            System.out.println("-------------------------");
        }
    }

    @Override
    public void updateOrder(String id) {
        Order order = null;

        for (Order o : orders) {
            if (o.getId().equals(id)) {
                order = o;
                break;
            }
        }

        if (order == null) {
            System.out.println("Khong tim thay don hang!");
            return;
        }

        System.out.println("1. Xac nhan don hang");
        System.out.println("2. Huy don hang");
        System.out.print("Nhap lua chon: ");
        int chon = Integer.parseInt(sc.nextLine());

        if (chon == 1) {
            order.confirm();
            System.out.println("Cap nhat don hang thanh cong!");
        } else if (chon == 2) {
            order.cancel();
            System.out.println("Huy don hang thanh cong!");
        } else {
            System.out.println("Lua chon khong hop le!");
        }
    }

    @Override
    public void deleteOrder(String id) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(id)) {
                orders.remove(i);
                System.out.println("Xoa don hang thanh cong!");
                return;
            }
        }

        System.out.println("Khong tim thay don hang!");
    }
}