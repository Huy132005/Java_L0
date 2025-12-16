package org.example;

import java.io.*;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static org.example.SinhVien.*;

public class Main {
    private static final String FILE_NAME = "sinhvien_data.ser";
    public static void main(String[] args) {
        SinhVien.createSinhVien("PH54570", "CD FPT",2023, 7);
        SinhVien.createSinhVien("Ps", "s",2023, 5);
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Tìm sinh viên theo ID");
            System.out.println("5. TỶ LỆ HỌC LỰC SINH VIÊN");
            System.out.println("6. Hiển thị Tỷ lệ Điểm TB ");
            System.out.println("7. Loc sinh vien theo hoc luc ");
            System.out.println("8. Luu flie sinh vien");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addSV();
                    break;
                case 2:
                    updateSV();
                    break;
                case 3:
                    deleteSV();
                    break;
                case 4:
                    readById();
                    break;
                case 5:
                    inTyLeHocLuc();
                    break;
                case 6:
                    inTyLeDiemTB();
                    break;
                case 7:
                    timKiemSV();
                    break;
                case 8:
                    saveData();
                    System.out.println("Dữ liệu đã được lưu và chương trình kết thúc. Tạm biệt!");
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);
    }
    public static void readById(){
        Scanner sc = new Scanner(System.in);
        int id;
        while (true) {
            System.out.print("Nhập id sinh viên cần tìm: ");
            String input = sc.nextLine().trim();

            // chỉ cho số nguyên dương
            if (!input.matches("\\d+")) {
                System.out.println("ID phải là số nguyên dương!");
                continue;
            }

            id = Integer.parseInt(input);

            if (id <= 0) {
                System.out.println("ID phải > 0!");
                continue;
            }

            break;
        }


        SinhVien sv = SinhVien.timKiemSV(id);

        if(sv == null){
            System.out.println("k co du lieu phu hop");
        }
        else {
            System.out.println("ket qua tim kiem: ");
            System.out.println(sv.toString());
        }
    }
    public static void updateSV(){
        Scanner sc = new Scanner(System.in);
        int id;
        while (true) {
            System.out.println("Nhập id sinh viên cần update: ");
            String input = sc.nextLine().trim();

            // Chỉ cho phép số nguyên dương
            if (!input.matches("[1-9]\\d*")) {
                System.out.println("ID phải là số nguyên dương, không chứa chữ, không số thập phân, không số âm!");
                continue;
            }

            id = Integer.parseInt(input);
            break;
        }

        SinhVien sv = SinhVien.timKiemSV(id);
        if(sv == null){
            System.out.println("Sinh vien k ton tai voi ID = " + id);
            return;
        }

        System.out.println("Thong tin sinh vien hien tai: ");
        System.out.println(sv);

        System.out.println("-------------------------------");
        System.out.println("Nhap thong tin moi: ");

        System.out.println("Ma sinh vien moi: ");
        String maMoi = sc.nextLine();
        if(!maMoi.isEmpty()){
            sv.setMaSinhVien(maMoi);
        }

        System.out.println("Truong moi: ");
        String truongMoi = sc.nextLine();
        if(!truongMoi.isEmpty()){
            sv.setTruongHoc(truongMoi);
        }
        System.out.println("Nam bat dau moi: ");
        String namMoi = sc.nextLine().trim();

        if (!namMoi.isEmpty()) {

            // chỉ cho phép đúng 4 chữ số
            if (!namMoi.matches("\\d{4}")) {
                System.out.println("Năm phải là số gồm đúng 4 chữ số!");
            } else {
                int namBatDau = Integer.parseInt(namMoi);

                if (namBatDau >= SinhVien.MIN_NAM_HOC
                        && namBatDau <= SinhVien.MAX_NAM_HOC) {

                    sv.setNamBatBauHoc(namBatDau);

                } else {
                    System.out.println("Năm không nằm trong khoảng cho phép!");
                }
            }
        }

        System.out.println("Diem Trung binh moi: ");
        String diemMoi = sc.nextLine().trim();

        if (!diemMoi.isEmpty()) {

            // chỉ cho số (nguyên hoặc thập phân), không âm
            if (!diemMoi.matches("\\d+(\\.\\d+)?")) {
                System.out.println("Điểm phải là số, không được chứa chữ hoặc ký tự đặc biệt!");
            } else {
                double diemMoiValue = Double.parseDouble(diemMoi);

                if (diemMoiValue >= SinhVien.MIN_DIEM_TRUNG_BINH
                        && diemMoiValue <= SinhVien.MAX_DIEM_TRUNG_BINH) {

                    sv.setDiemTrungBinh(diemMoiValue);

                } else {
                    System.out.println("Điểm không hợp lệ (ngoài khoảng cho phép).");
                }
            }
        }

        if(!sv.validate()){
            System.out.println("Du lieu k hop le");
            return;
        }
        System.out.println("\n✅ Cập nhật thành công!");
        System.out.println("Thông tin mới:");
        System.out.println(sv);
    }
    public static void deleteSV(){
        Scanner sc = new Scanner(System.in);

        int id;
        while (true) {
            System.out.println("Nhập id sinh viên cần delete: ");
            String input = sc.nextLine().trim();

            // Chỉ cho phép số nguyên dương
            if (!input.matches("[1-9]\\d*")) {
                System.out.println("ID phải là số nguyên dương, không chứa chữ, không số thập phân, không số âm!");
                continue;
            }

            id = Integer.parseInt(input);
            break;
        }

        int index = SinhVien.findIndexById(id);

        if(index == -1){
            System.out.println("K tim thay sinh voi ID = " + id);
            return;
        }
        for (int i = index; i < size - 1; i++){
            dsSinhVien[i] = dsSinhVien[i + 1];
        }

        dsSinhVien[size - 1] = null;

        size--;

        System.out.println("Xoa thanh cong");
    }
    public static void addSV(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Them sinh vien");
        System.out.println("Nhap ma sinh vien: ");
        String ma = sc.nextLine().trim();


        System.out.print("Nhập trường học: ");
        String truong = sc.nextLine().trim();

        int nam;

        while (true) {
            System.out.print("Nhập năm bắt đầu học: ");
            String input = sc.nextLine().trim();

            // đúng 4 chữ số, không âm, không chữ
            if (!input.matches("[1-9]\\d{3}")) {
                System.out.println("Năm phải là số nguyên dương gồm 4 chữ số!");
                continue;
            }

            nam = Integer.parseInt(input);

            if (nam < SinhVien.MIN_NAM_HOC || nam > SinhVien.MAX_NAM_HOC) {
                System.out.println("Năm không hợp lệ!");
                continue;
            }

            break;
        }


        System.out.print("Nhập điểm trung bình (0 - 10): ");
        double diem;

        while (true) {
            System.out.print("Nhập điểm trung bình: ");
            String input = sc.nextLine().trim();

            if (!input.matches("\\d+(\\.\\d+)?")) {
                System.out.println("Điểm phải là số!");
                continue;
            }

            diem = Double.parseDouble(input);

            if (diem < MIN_DIEM_TRUNG_BINH || diem > MAX_DIEM_TRUNG_BINH) {
                System.out.println("Điểm trung bình không hợp lệ!");
                continue;
            }

            break;
        }


        HocLuc hocLuc = tinhHocLuc(diem);

        SinhVien sv = new SinhVien(ma, truong, nam, diem, hocLuc);

        ensureCapacity();

        dsSinhVien[size] = sv;
        size++;

        if(!sv.validate()){
            System.out.println("Du lieu k hop le");
            return;
        }

        System.out.println("Thêm sinh viên thành công!");
        System.out.println("Thông tin sau khi thêm:");
        System.out.println(sv);

    }
    public static void inTyLe(String tenHocLuc, int soLuong) {
        double tyLe = (double) soLuong / size * 100;
        System.out.printf("%-12s : %.2f%% (%d SV)%n", tenHocLuc, tyLe, soLuong);
    }
    public static void inTyLeHocLuc() {
        System.out.println("\n--- TỶ LỆ SINH VIÊN THEO HỌC LỰC ---");

        Map<HocLuc, Integer> thongKe = new EnumMap<>(HocLuc.class);

        for (HocLuc hl : HocLuc.values()) {
            thongKe.put(hl, 0);
        }

        for (int i = 0; i < size; i++) {
            SinhVien sv = dsSinhVien[i];
            if (sv != null) {
                HocLuc hocLuc = sv.getHocLuc();
                thongKe.put(hocLuc, thongKe.get(hocLuc) + 1);
            }
        }


        for (Map.Entry<HocLuc, Integer> entry : thongKe.entrySet()) {
            String tenHocLuc = entry.getKey().toString();
            int soLuong = entry.getValue();


            inTyLe(tenHocLuc, soLuong);
        }
    }
    public static void inTyLeDiemTB(){
        System.out.println("Ty le diem trung binh: ");

        if(size == 0){
            System.out.println("Danh sách sinh viên hiện đang trống.");
            return;
        }
        Map<Double, Integer> thongKeDiem = new HashMap<>();

        for (int i = 0; i < size;i++){
            SinhVien sv = dsSinhVien[i];
            if(sv != null){
                double diem = sv.getDiemTrungBinh();

                thongKeDiem.put(diem, thongKeDiem.getOrDefault(diem, 0) + 1);
            }
        }

        System.out.println("Kết quả thống kê điểm:");

        thongKeDiem.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    double diem = entry.getKey();
                    int soLuong = entry.getValue();

                    double tyle = (double) soLuong/size * 100;

                    System.out.printf("Điểm %.2f: %.2f%% (%d SV)%n", diem, tyle, soLuong);

                });
        System.out.println("Tổng số sinh viên: " + size);
    }

    public static void timKiemSV(){
        Scanner sc = new Scanner(System.in);

        System.out.println("TÌM KIẾM SINH VIÊN THEO HỌC LỰC");

        System.out.println("==================================");

        System.out.println("Các học lực hợp lệ:");

        StringBuilder validHocLuc = new StringBuilder();

        for (HocLuc hl : HocLuc.values()){
            validHocLuc.append(hl.name()).append(", ");

        }
        System.out.println("(" + validHocLuc + ")");

        System.out.print("Nhập Học lực cần tìm (Ví dụ: GIOI): ");
        String inputHocLucStr = sc.nextLine().trim().toUpperCase();

        HocLuc hocLucCanTim = null;
        try {
            // Chuyển đổi chuỗi nhập vào thành hằng số enum HocLuc
            hocLucCanTim = HocLuc.valueOf(inputHocLucStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Học lực '" + inputHocLucStr + "' không hợp lệ.");
            return;
        }

        System.out.println("\n--- DANH SÁCH SINH VIÊN ĐẠT HỌC LỰC " + hocLucCanTim + " ---");
        boolean found = false;

        // 2. Lặp qua danh sách sinh viên và lọc
        for (int i = 0; i < size; i++) {
            SinhVien sv = dsSinhVien[i];
            if (sv != null) {

                if (sv.getHocLuc() == hocLucCanTim) {
                    System.out.println(sv);
                    found = true;
                }
            }
        }


        if (!found) {
            System.out.println("Không tìm thấy sinh viên nào đạt Học lực: " + hocLucCanTim);
        }

    }
    public static void saveData() {
        try (
                FileOutputStream fos = new FileOutputStream(FILE_NAME);
                ObjectOutputStream oos = new ObjectOutputStream(fos)
        ) {
            oos.writeInt(size);
            oos.writeObject(dsSinhVien);

            System.out.println("Dữ liệu sinh viên đã được lưu vào " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Lỗi khi lưu dữ liệu: " + e.getMessage());
        }
    }

}