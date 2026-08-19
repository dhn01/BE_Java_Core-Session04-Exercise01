package vn.edu.rikkei.session04.ex01;

import java.util.Arrays;
import java.util.Scanner;

public class WarehouseInventoryInspection {
    public static void main(String[] args) {

        // Min giá trị
        final int MIN_ITEMS = 3;
        final int MAX_ITEMS = 50;

        Scanner sc = new Scanner(System.in);
        System.out.println("--- HỆ THỐNG KIỂM KÊ TỒN KHO TRUNG CHUYỂN ---");

        // Nhập vào n trong khoảng MIN_ITEMS->MAX_ITEMS
        int n;
        do {
            try {
                System.out.print("Nhập số mặt hàng cần kiểm kê (N): ");
                n = Integer.parseInt(sc.nextLine());
                if (n < MIN_ITEMS || n > MAX_ITEMS) {
                    System.err.println("Bạn nhập ngoài khoảng giá trị. Vui lòng nhập vào số tự nhiên từ (" + MIN_ITEMS + "-" + MAX_ITEMS + ")");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.err.println("Bạn nhập sai định dạng dữ liệu. Vui lòng nhập vào số tự nhiên từ (" + MIN_ITEMS + "-" + MAX_ITEMS + ")");
            }
        } while (true);

        // Khởi tạo mảng
        int[] stock = new int[n];

        // Khởi tổng số hàng tồn kho
        int totalStock = 0;

        // Số lượng tồn kho nhỏ nhất
        int minStock = 0;

        // Chỉ số tồn kho nhỏ nhất
        int minIndex = 0;

        // Nhập giá trị cho từng phần tử
        for (int i = 0; i < n; i++) {

            // Nhập giá trị
            do {
                try {
                    System.out.printf("Nhập số lượng tồn Mã hàng #%d: ", i);
                    stock[i] = Integer.parseInt(sc.nextLine());
                    if (stock[i] < 0) {
                        System.err.println("Bạn nhập vào số lượng < 0. Vui lòng nhập vào số tự nhiên >= 0.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.err.println("Bạn nhập sai định dạng dữ liệu. Vui lòng nhập vào số tự nhiên >= 0.");
                }
            } while (true);
            totalStock += stock[i];
            if (i == 0) {
                minStock = stock[i];
            } else if (stock[i] < minStock) {
                minStock = stock[i];
                minIndex = i;
            }
        }

        System.out.printf("""
                        +-------------------------------------------------------+
                        |              BÁO CÁO KIỂM KÊ TỒN KHO HÀNG             |
                        +-------------------------------------------------------+
                        | Danh sách tồn kho:           %s   |
                        | Tổng sản phẩm tồn kho:       %d sản phẩm             |
                        | Tồn kho bình quân:           %.2f sản phẩm/mã       |
                        |-------------------------------------------------------|
                        | CẢNH BÁO NHẬP HÀNG KHẨN CẤP:                          |
                        |  -> Mã hàng #%d có tồn kho thấp nhất: %d sản phẩm       |
                        +-------------------------------------------------------+
                        """,
                Arrays.toString(stock),
                totalStock,
                (double) totalStock / n,
                minIndex,
                minStock
        );

        sc.close();

    }
}
