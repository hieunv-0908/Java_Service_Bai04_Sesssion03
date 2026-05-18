package re.bai4_session03.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import re.bai4_session03.entity.SinhVien;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(value = "/sinhvien", produces = {"application/json", "application/xml"})
    public List<SinhVien> getDanhSachSinhVien() {
        List<SinhVien> danhSach = new ArrayList<>();

        danhSach.add(new SinhVien("SV001", "Nguyễn Văn A", 8.5));
        danhSach.add(new SinhVien("SV002", "Trần Thị B", 6.8));
        danhSach.add(new SinhVien("SV003", "Lê Hoàng C", 9.2));
        danhSach.add(new SinhVien("SV004", "Phạm Minh D", 5.5));
        danhSach.add(new SinhVien("SV005", "Vũ Tuyết E", 7.4));

        return danhSach;
    }
}

