# Phần 1 - Phân tích lỗi trong khai báo của Junior dev

Đoạn code:

```java
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
```

## 1. Dùng `@PostMapping` sai với nghiệp vụ cập nhật

`POST` dùng để tạo mới tài nguyên.  
Nghiệp vụ ở đề bài là cập nhật sản phẩm theo ID, nên phải dùng `@PutMapping`.

Nếu giữ `@PostMapping`, API sẽ sai ngữ nghĩa REST và dễ gây hiểu nhầm cho client.

## 2. Kiểu của `productId` không phù hợp

Trong hệ thống CRUD sản phẩm, `productId` thường là kiểu số như `Long` hoặc `Integer`.  
Khai báo `String productId` làm cho việc tra cứu và so khớp ID kém chặt chẽ hơn, dễ phát sinh lỗi chuyển kiểu hoặc lệch kiểu giữa path variable và tầng dữ liệu.

Nên khai báo:

```java
@PathVariable Long productId
```

## 3. Điểm cần sửa thêm trong thực tế

Với endpoint cập nhật, nếu `productId` không tồn tại thì không nên trả về `Product` như bình thường.  
Nên trả về `404 Not Found` kèm thông báo lỗi rõ ràng.

## Kết luận ngắn

Hai lỗi chính trong khai báo trên là:

1. Dùng `@PostMapping` thay vì `@PutMapping`.
2. Dùng `String productId` thay vì kiểu ID phù hợp như `Long`.
