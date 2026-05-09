// OrderRequest.java
package com.example.customerdetails.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * 使用显式 getter/setter，便于 Jackson 绑定且保证 SpEL（如 #req.userId）能解析属性。
 */
@Data
public class OrderRequest {
    private Long userId;
    private Long productId;
//
//    public Long getUserId() {
//        return userId;
//    }
//
//    public void setUserId(Long userId) {
//        this.userId = userId;
//    }
//
//    public Long getProductId() {
//        return productId;
//    }
//
//    public void setProductId(Long productId) {
//        this.productId = productId;
//    }
}
