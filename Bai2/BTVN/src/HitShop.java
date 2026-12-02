
import model.*;
import java.util.Scanner;
import java.io.IOException;

public class HitShop {
    static Scanner sc = new Scanner(System.in);

    static ProductService productService = new ProductServiceImpl();
    static OrderService orderService = new OrderServiceImpl(sc);

    public static void main(String[] args) {
        int chon = -1;

        do {
            System.out.println("\n===== HITSHOP - QUAN LY DON HANG =====");
            System.out.println("1. Them don hang");
            System.out.println("2. Xem danh sach don hang");
            System.out.println("3. Sua don hang theo ID");
            System.out.println("4. Xoa don hang theo ID");
            System.out.println("5. Kiem tra san pham co dat khong");
            System.out.println("6. Thanh toan don hang");
            System.out.println("7. Luu danh sach don hang ra file");
            System.out.println("8. Doc danh sach don hang tu file");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lua chon phai la so nguyen.");
                continue;
            }

            switch (chon) {
                case 1:
                    try {
                        themDonHang();
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    orderService.printOrders();
                    break;

                case 3:
                    System.out.print("Nhap ID don hang can sua: ");
                    String idSua = sc.nextLine();

                    try {
                        orderService.updateOrder(idSua);
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Nhap ID don hang can xoa: ");
                    String idXoa = sc.nextLine();

                    try {
                        orderService.deleteOrder(idXoa);
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    kiemTraSanPham();
                    break;

                case 6:
                    try {
                        thanhToan();
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 7:
                    try {
                        OrderFileStore.ghiFile(
                                ((OrderServiceImpl) orderService).getOrders()
                        );
                    } catch (IOException e) {
                        System.out.println("Khong the ghi file.");
                    }
                    break;

                case 8:
                    try {
                        OrderFileStore.docFile();
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Cam on ban da su dung HITSHOP!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }

    public static void themDonHang() {
        System.out.print("Nhap ma khach hang: ");
        String maKH = sc.nextLine();

        System.out.print("Nhap ten khach hang: ");
        String tenKH = sc.nextLine();

        System.out.print("Nhap so dien thoai: ");
        String sdt = sc.nextLine();

        Customer customer = new Customer(maKH, tenKH, sdt);

        System.out.print("Nhap ma don hang: ");
        String maDH = sc.nextLine();

        Order order = new Order(maDH, customer);

        System.out.print("Nhap so loai san pham: ");
        int n = Integer.parseInt(sc.nextLine());

        if (n <= 0) {
            throw new IllegalArgumentException("So loai san pham phai lon hon 0!");
        }

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- SAN PHAM THU " + (i + 1) + " ---");

            System.out.println("1. San pham thong thuong");
            System.out.println("2. Sach");
            System.out.println("3. Banh");
            System.out.print("Chon loai san pham: ");
            int loai = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap ID san pham: ");
            String id = sc.nextLine();

            System.out.print("Nhap ten san pham: ");
            String ten = sc.nextLine();

            System.out.print("Nhap gia: ");
            double gia = Double.parseDouble(sc.nextLine());

            System.out.print("Nhap ton kho: ");
            int tonKho = Integer.parseInt(sc.nextLine());

            Product product;

            if (loai == 1) {
                product = new GeneralProduct(id, ten, gia, tonKho);
            } else if (loai == 2) {
                System.out.print("Nhap ten tac gia: ");
                String author = sc.nextLine();

                product = new Book(id, ten, gia, tonKho, author);
            } else if (loai == 3) {
                System.out.print("Nhap thuong hieu: ");
                String brand = sc.nextLine();

                product = new Cake(id, ten, gia, tonKho, brand);
            } else {
                throw new IllegalArgumentException("Loai san pham khong hop le!");
            }

            System.out.print("Nhap so luong mua: ");
            int soLuong = Integer.parseInt(sc.nextLine());

            CartItem item = new CartItem(product, soLuong);

            productService.addProduct(product);
            order.addItem(item);
        }

        orderService.addOrder(order);

        System.out.println("Tong tien don hang: " + order.getTotal());
    }

    public static void kiemTraSanPham() {
        System.out.print("Nhap ID san pham: ");
        String id = sc.nextLine();

        try {
            Product product = productService.findById(id);

            System.out.println(product.getDescription());

            if (product.isExpensive()) {
                System.out.println("Day la san pham dat!");
            } else {
                System.out.println("Day khong phai san pham dat!");
            }

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void thanhToan() {
        System.out.print("Nhap ID don hang: ");
        String orderId = sc.nextLine();

        System.out.println("1. Thanh toan qua MoMo");
        System.out.println("2. Thanh toan qua HITBank");
        System.out.print("Chon hinh thuc thanh toan: ");

        int chon = Integer.parseInt(sc.nextLine());

        PaymentService paymentService;

        if (chon == 1) {
            paymentService = new MoMoPaymentService();
        } else if (chon == 2) {
            paymentService = new BankPaymentService();
        } else {
            throw new IllegalArgumentException("Hinh thuc thanh toan khong hop le!");
        }

        paymentService.pay(orderId);
    }
}
