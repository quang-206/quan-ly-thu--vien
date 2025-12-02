/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapcanhan;
import java.util.Date;
import java.util.Scanner;
/**
 *
 * @author Cao Phạm Nhật Quang
 */
public class Test {
    static Scanner sc = new Scanner(System.in);
    static QuanLyThuVien ql = new QuanLyThuVien();

    public static void main(String[] args) {
        
        taoDuLieuMau();

        int chon = 0;
        do {
            System.out.println("\n====== MENU QUAN LY THU VIEN ======");
            System.out.println("1. Them Sach moi");
            System.out.println("2. Them Thanh Vien moi");
            System.out.println("3. Tao Phieu Muon");
            System.out.println("4. Hien thi danh sach Phieu Muon");
            System.out.println("5. Ghi du lieu ra File");
            System.out.println("6. Doc du lieu tu File");
            System.out.println("7. Xoa (Sach, Nguoi, Phieu)");
            System.out.println("8. Tim Kiem (Sach, Nguoi, Phieu)");
            System.out.println("0. Thoat chuong trinh");
            System.out.print(">> Moi ban chon chuc nang: ");
            
            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                continue;
            }

            switch (chon) {
                case 1: chucNangThemSach(); break;
                case 2: chucNangThemThanhVien(); break;
                case 3: chucNangTaoPhieuMuon(); break;
                case 4: chucNangHienThi(); break;
                case 5: ql.ghiDuLieu(); break;
                case 6: ql.docDuLieu(); break;
                case 7: chucNangXoa(); break;
                case 8: chucNangTimKiem(); break;
                case 0: System.out.println("Ket thuc chuong trinh. Tam biet!"); break;
                default: System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private static void taoDuLieuMau() {
        Sach s1 = new Sach("S01", "NXB Kim Dong", 2023, "To Hoai", 150, "Truyen");
        Bao b1 = new Bao("B01", "NXB Tre", 2025, new Date());
        ThanhVien tv1 = new ThanhVien("TV01", "Nguyen Van A", "0909", "a@mail.com");
        
        ql.themTaiLieu(s1);
        ql.themTaiLieu(b1);
        ql.themPerson(tv1);
        System.out.println(">> Da khoi tao du lieu mau thanh cong!");
    }

    private static void chucNangThemSach() {
        System.out.println("--- Them Sach Moi ---");
        System.out.print("Nhap Ma Sach: "); String ma = sc.nextLine();
        System.out.print("Nhap NXB: "); String nxb = sc.nextLine();
        System.out.print("Nhap Ten Tac Gia: "); String tg = sc.nextLine();
        System.out.print("Nhap So Trang: "); int trang = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap The Loai: "); String tl = sc.nextLine();

        Sach s = new Sach(ma, nxb, 2024, tg, trang, tl);
        ql.themTaiLieu(s);
        System.out.println(">> Da them sach: " + ma);
    }

    private static void chucNangThemThanhVien() {
        System.out.println("--- Them Thanh Vien ---");
        System.out.print("Nhap Ma TV: "); String ma = sc.nextLine();
        System.out.print("Nhap Ho Ten: "); String ten = sc.nextLine();
        System.out.print("Nhap SDT: "); String sdt = sc.nextLine();
        
        ThanhVien tv = new ThanhVien(ma, ten, sdt, "email@demo.com");
        ql.themPerson(tv);
        System.out.println(">> Da them thanh vien: " + ten);
    }

    private static void chucNangTaoPhieuMuon() {
        System.out.println("--- Tao Phieu Muon ---");
        System.out.print("Nhap Ma Phieu Muon: "); String maPM = sc.nextLine();
        
        System.out.print("Nhap Ma Thanh Vien muon: "); String maTV = sc.nextLine();
        Person p = ql.timPerson(maTV);
        
        if (p == null || !(p instanceof ThanhVien)) {
            System.out.println("Loi: Khong tim thay thanh vien nay!");
            return;
        }

        PhieuMuon pm = new PhieuMuon(maPM, new Date(), new Date(), (ThanhVien)p);

        while (true) {
            System.out.print("Nhap Ma Sach can muon (hoac go 'exit' de dung): ");
            String maSach = sc.nextLine();
            if (maSach.equalsIgnoreCase("exit")) break;

            TaiLieu tl = ql.timTaiLieu(maSach);
            if (tl != null) {
                pm.themTaiLieu(tl);
                System.out.println("-> Da them sach vao phieu.");
            } else {
                System.out.println("-> Khong tim thay ma sach nay!");
            }
        }

        ql.themPhieuMuon(pm);
        System.out.println(">> Tao phieu muon thanh cong!");
    }
    
    private static void chucNangHienThi() {
        System.out.println("--- Danh Sach Phieu Muon ---");
        if (ql.getDsPhieuMuon().isEmpty()) {
            System.out.println("(Danh sach rong)");
        } else {
            for (PhieuMuon pm : ql.getDsPhieuMuon().values()) {
                System.out.println(pm.toString());
            }
        }
    }
    
    private static void chucNangXoa() {
        System.out.println("\n--- XOA DU LIEU ---");
        System.out.println("1. Xoa Tai Lieu");
        System.out.println("2. Xoa Nguoi");
        System.out.println("3. Xoa Phieu Muon");
        System.out.print("Chon: ");
        int chon = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap MA can xoa: ");
        String ma = sc.nextLine();

        boolean kq = false;
        
        if (chon == 1) {
             kq = ql.xoaTaiLieu(ma); 
        } else if (chon == 2) {
             kq = ql.xoaPerson(ma);
        } else if (chon == 3) {
             kq = ql.xoaPhieuMuon(ma);
        }

        if (kq) System.out.println(">> DA XOA THANH CONG!");
        else System.out.println(">> Xoa that bai (Khong tim thay ma).");
    }

    private static void chucNangTimKiem() {
        System.out.println("\n--- TIM KIEM ---");
        System.out.println("1. Tim Tai Lieu");
        System.out.println("2. Tim Nguoi");
        System.out.println("3. Tim Phieu Muon");
        System.out.print("Chon: ");
        
        try {
            int chon = Integer.parseInt(sc.nextLine());
            System.out.print("Nhap MA can tim: ");
            String ma = sc.nextLine();

            if (chon == 1) {
                TaiLieu tl = ql.timTaiLieu(ma);
                if (tl != null) System.out.println("-> Thay: " + tl.getMaTaiLieu() + " - " + tl.getNhaXuatBan());
                else System.out.println("-> Khong thay.");
            } 
            else if (chon == 2) {
                Person p = ql.timPerson(ma);
                if (p != null) System.out.println("-> Thay: " + p.getHoTen());
                else System.out.println("-> Khong thay.");
            }
            else if (chon == 3) {
                PhieuMuon pm = ql.timPhieuMuon(ma);
                if (pm != null) System.out.println("-> Thay: " + pm.toString());
                else System.out.println("-> Khong thay.");
            }
        } catch (Exception e) {
            System.out.println("Nhap sai dinh dang!");
        }
    }
}