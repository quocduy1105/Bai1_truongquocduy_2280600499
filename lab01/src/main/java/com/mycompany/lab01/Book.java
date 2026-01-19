
package com.mycompany.lab01;

import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private long price;

    // Constructor mac dinh
    public Book() {}

    // Getter de phuc vu Stream API trong lop Main
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public long getPrice() { return price; }

    // Ham nhap thong tin (khong dau)
    public void input() {
        Scanner x = new Scanner(System.in);
        System.out.print("Nhap ma sach: ");
        this.id = Integer.parseInt(x.nextLine());
        System.out.print("Nhap ten sach: ");
        this.title = x.nextLine();
        System.out.print("Nhap Tac gia: ");
        this.author = x.nextLine();
        System.out.print("Nhap Don gia: ");
        this.price = x.nextLong();
    }

    // Ham xuat thong tin su dung Text Block
    public void output() {
        String msg = """
                BOOK: id= %d, title=%s, author=%s, price=%d""".formatted(id, title, author, price);
        System.out.println(msg);
    }
}
