package com.bank.digital.transaction.s07_bai2.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    public void addProduct(String name){
        System.out.println("Đang thêm sản phẩm: " + name);
    }
    public void getProduct(String name){
        System.out.println("Đang lấy sản phẩm: " + name);
    }
}
