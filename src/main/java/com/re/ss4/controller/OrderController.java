package com.re.ss4.controller;

import com.re.ss4.entity.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @PostMapping
    public Order createdOrder(@RequestBody Order newOrder) {
        String generatedId = UUID.randomUUID().toString();

        newOrder.setOrderId(generatedId);

        return newOrder;
    }
}

/**
 * Phần 1 - Lý thuyết: POST và PUT khác nhau như thế nào?
 *
 * Bảng so sánh nhanh:
 * - Mục đích:
 *   + POST: Tạo mới một tài nguyên.
 *   + PUT: Cập nhật/ghi đè một tài nguyên đã biết ID (hoặc tạo mới nếu client chủ động ID).
 * - Tính idempotent:
 *   + POST: Không idempotent (gửi cùng request nhiều lần có thể tạo nhiều bản ghi).
 *   + PUT: Idempotent (gửi nhiều lần, kết quả cuối cùng vẫn là 1 trạng thái tài nguyên).
 * - Endpoint thường dùng:
 *   + POST /api/v1/orders
 *   + PUT /api/v1/orders/{orderId}
 * - Cơ chế sinh ID:
 *   + POST: Server thường tự sinh ID.
 *   + PUT: Client thường gửi sẵn ID (qua URL/Body).
 *
 * Ai đúng trong tình huống này?
 * - Đồng nghiệp B đúng: nên dùng POST /api/v1/orders.
 *
 * Lý do:
 * - Yêu cầu bài toán là backend tự sinh orderId, client không biết trước ID.
 * - Vì vậy client không thể gọi PUT /api/v1/orders/{id}.
 * - Hành vi "bấm Đặt hàng" nhiều lần có thể tạo nhiều đơn khác nhau, phù hợp với POST.
 *
 * Đồng nghiệp A sai ở đâu?
 * - Nhận định "đưa dữ liệu lên server thì dùng PUT" là chưa đầy đủ.
 * - Cả POST và PUT đều gửi body; điểm khác nhau nằm ở mục đích và tính idempotent.
 */
