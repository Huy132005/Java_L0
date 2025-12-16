package org.example;


import java.time.LocalDate;

class Nguoi {

    private static int idCounter = 1;
    private int id;

    private String ten;

    private LocalDate ngaySinh;

    private String diaChi;

    private double chieuCao;

    private double canNang;

    public Nguoi(String ten, LocalDate ngaySinh, String diaChi, double chieuCao, double canNang){
        this.id = idCounter++;
        this.ten = ten;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.canNang = canNang;
        this.chieuCao = chieuCao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public double getChieuCao() {
        return chieuCao;
    }

    public void setChieuCao(double chieuCao) {
        this.chieuCao = chieuCao;
    }

    public double getCanNang() {
        return canNang;
    }

    public void setCanNang(double canNang) {
        this.canNang = canNang;
    }

    @Override
    public String toString(){
        return "Ho ten: " + ten + " Ngay sinh: " + ngaySinh + " Dia chi: "
                + diaChi + " Can nang" + " Chieu cao: " + chieuCao;
    }
}
