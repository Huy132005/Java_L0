package org.example;

import java.io.Serializable;
import java.time.LocalDate;

class SinhVien extends Nguoi implements Serializable {
    public static SinhVien[] dsSinhVien = new SinhVien[10];
    public static int size = 0;
    private static final long serialVersionUID = 1L;
    public static final int  MIN_MA_LENGTH = 5;

    public static final int MAX_MA_LENGTH = 10;

    public static final int MIN_NAM_HOC = 2000;

    public  static final int MAX_NAM_HOC = 2030;

    public static final int MIN_DIEM_TRUNG_BINH = 0;

    public static final int MAX_DIEM_TRUNG_BINH = 10;

    private static int idCounter = 1;
    private int id;

    private String maSinhVien;

    private String truongHoc;

    private int namBatBauHoc;

    private double diemTrungBinh;

    private HocLuc hocLuc;

    public SinhVien(String maSinhVien, String truongHoc, int namBatBauHoc, double diemTrungBinh,HocLuc hocLuc){
        super("", LocalDate.now(), "", 0, 0); // Giá trị mặc định cho lớp cha
        this.id = idCounter++;
        this.maSinhVien = maSinhVien;
        this.truongHoc = truongHoc;
        this.namBatBauHoc = namBatBauHoc;
        this.diemTrungBinh = diemTrungBinh;
        this.hocLuc = hocLuc;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getTruongHoc() {
        return truongHoc;
    }

    public void setTruongHoc(String truongHoc) {
        this.truongHoc = truongHoc;
    }

    public int getNamBatBauHoc() {
        return namBatBauHoc;
    }

    public void setNamBatBauHoc(int namBatBauHoc) {
        this.namBatBauHoc = namBatBauHoc;
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public HocLuc getHocLuc() {
        return hocLuc;
    }

    public void setHocLuc(HocLuc hocLuc) {
        this.hocLuc = hocLuc;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        this.diemTrungBinh = diemTrungBinh;
    }
    public void display() {
        System.out.println("ID: " + " "+ id + " "+ " Ma sinh vien: " + " "+ maSinhVien + " "+ " Truong hoc: " + " "+ truongHoc+ " " +
                " Nam bat dau hoc: " + " "+ namBatBauHoc + " "+ " Diem trung binh: " + " "+ diemTrungBinh);
    }
    @Override
    public String toString(){
        return "Ma sinh vien: " + maSinhVien + "Truong hoc: " + truongHoc +
                "Nam bat dau hoc: " + namBatBauHoc + "Diem trung binh: " + diemTrungBinh + "Hoc luc: " + hocLuc;
    }

    //patten
    private boolean outOfRange(int value, int min, int max) {
        return value < min || value > max;
    }

    private boolean outOfRange(double value, double min, double max) {
        return value < min || value > max;
    }
    //Validate
    public boolean validate() {
    boolean isValid = true;
        // Mã SV
        if (outOfRange(maSinhVien.length(), MIN_MA_LENGTH, MAX_MA_LENGTH)) {
            System.out.println("Mã sinh viên phải dài từ "
                    + MIN_MA_LENGTH + " đến " + MAX_MA_LENGTH + " ký tự.");
            isValid = false;
        }

        // Năm học
        if (outOfRange(namBatBauHoc, MIN_NAM_HOC, MAX_NAM_HOC)) {
            System.out.println("Năm bắt đầu học phải từ "
                    + MIN_NAM_HOC + " đến " + MAX_NAM_HOC + ".");
            isValid = false;
        }

        // Điểm TB
        if (outOfRange(diemTrungBinh, MIN_DIEM_TRUNG_BINH, MAX_DIEM_TRUNG_BINH)) {
            System.out.println("Điểm trung bình phải từ "
                    + MIN_DIEM_TRUNG_BINH + " đến " + MAX_DIEM_TRUNG_BINH + ".");
            isValid = false;
        }
         return isValid;
    }
     public static void createSinhVien(String maSinhVien, String truongHoc, int namBatBauHoc, double diemTrungBinh){
           if(maSinhVien == null || maSinhVien.trim().isEmpty()){
               System.out.println("Ma sv k đc  trong");
               return;
           }
           if(truongHoc == null || truongHoc.trim().isEmpty()){
               System.out.println("k dc ể trong ten truong");
               return;
           }
           if(namBatBauHoc > 2025){
               System.out.println("Nam bat dau k dc lon hon nam hien tai");
               return;
           }
           if(diemTrungBinh < 0 || diemTrungBinh > 10){
               System.out.println("Diem trung k dc nho hon 0 và lon hon 10");
               return;
           }
           SinhVien sv = new SinhVien(maSinhVien,truongHoc, namBatBauHoc, diemTrungBinh, tinhHocLuc(diemTrungBinh));

           SinhVien.dsSinhVien[SinhVien.size] = sv;
           SinhVien.size++;

           System.out.println("Them thanh cong");
           sv.display();
     }
     public static SinhVien timKiemSV(int id) {
         for (int i = 0; i < size; i++) {
             if (dsSinhVien[i].getId() == id) {
                 return dsSinhVien[i];
             }
         }
         return null;
     }
     public static int findIndexById(int id){
        for(int i = 0; i < size;i++){
          if (dsSinhVien[i].getId() == id){
              return i;
          }
        }
        return -1;
     }
     public static void  ensureCapacity(){
        if(size >= dsSinhVien.length){

            SinhVien[] newArr = new SinhVien[dsSinhVien.length * 2];

            for (int i = 0; i < dsSinhVien.length;i++){
                newArr[i] = dsSinhVien[i];
            }

            dsSinhVien = newArr;

            System.out.println("Mo rong kich thuoc cua mang len: " + dsSinhVien.length);
        }
    }
    public static HocLuc tinhHocLuc(double diem) {
        if (diem < 3) return HocLuc.KEM;
        else if (diem < 5) return HocLuc.YEU;
        else if (diem < 6.5) return HocLuc.TRUNG_BINH;
        else if (diem < 7.5) return HocLuc.KHA;
        else if (diem < 9) return HocLuc.GIOI;
        return HocLuc.XUAT_SAC;
    }

}
