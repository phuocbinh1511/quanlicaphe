package com.mycompany.quanlicaphe;

import java.util.List;

public interface IReadWrite {
    // Kiểu cũ, linh hoạt: nhận tham số tên file và dữ liệu
    List<Object> readData(String fileName);
    void writeData(String fileName, List<Object> data);
}