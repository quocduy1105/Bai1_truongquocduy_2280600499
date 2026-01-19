
package com.mycompany.lab01;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);
        
        // Menu su dung Text Block
        String msg = """
                Chuong trinh quan ly sach
                1. Them 1 cuon sach
                2. Xoa 1 cuon sach
                3. Thay doi sach
                4. Xuat thong tin
                5. Tim sach Lap trinh
                6. Lay sach toi da theo gia
                7. Tim kiem theo tac gia
                0. Thoat
                Chon chuc nang: """;

        int chon = 0;
        do {
            System.out.print(msg);
            chon = x.nextInt();
            switch (chon) {
                case 1 -> {
                    // Them moi sach
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                }
                case 2 -> {
                    // Xoa sach dung Stream
                    System.out.print("Nhap vao ma sach can xoa: ");
                    int bookId = x.nextInt();
                    try {
                        Book find = listBook.stream()
                                .filter(p -> p.getId() == bookId)
                                .findFirst()
                                .orElseThrow();
                        listBook.remove(find);
                        System.out.println("Da xoa sach thanh cong");
                    } catch (Exception e) {
                        System.out.println("Khong tim thay ma sach");
                    }
                }
                case 3 -> {
                    // Tim de thay doi
                    System.out.print("Nhap vao ma sach can dieu chinh: ");
                    int bookId = x.nextInt();
                    try {
                        Book find = listBook.stream()
                                .filter(p -> p.getId() == bookId)
                                .findFirst()
                                .orElseThrow();
                        find.input(); // Goi lai ham nhap de ghi de du lieu
                        System.out.println("Cap nhat thanh cong");
                    } catch (Exception e) {
                        System.out.println("Khong tim thay ma sach");
                    }
                }
                case 4 -> {
                    // Xuat toan bo danh sach
                    System.out.println("\n Xuat thong tin danh sach ");
                    listBook.forEach(p -> p.output());
                }
                case 5 -> {
                    // Tim sach co tieu de chua "lap trinh"
                    List<Book> list5 = listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lap trinh"))
                            .toList();
                    list5.forEach(Book::output);
                }
                case 6 -> {
                    // Chuc nang 6: Lay toi da K sach co gia <= P
                    System.out.print("Nhap so luong toi da (K): ");
                    int K = Integer.parseInt(x.nextLine());
                    System.out.print("Nhap muc gia toi da (P): ");
                    double P = Double.parseDouble(x.nextLine());

                    listBook.stream()
                            .filter(s -> s.getPrice() <= P)
                            .limit(K) // Gioi han lay K phan tu
                            .forEach(Book::output);
                }
                case 7 -> {
                    // Chuc nang 7: Tim kiem theo danh sach tac gia (dung HashSet)
                    System.out.print("Nhap so luong tac gia can tim: ");
                    int n = Integer.parseInt(x.nextLine());
                    HashSet<String> tgSet = new HashSet<>();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap ten tac gia thu " + (i + 1) + ": ");
                        tgSet.add(x.nextLine().toLowerCase());
                    }

                    System.out.println("Ket qua tim kiem theo tac gia:");
                    listBook.stream()
                            .filter(s -> tgSet.contains(s.getAuthor().toLowerCase()))
                            .forEach(Book::output);
                }
                case 0 -> System.out.println("Tam biet!");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }
}
