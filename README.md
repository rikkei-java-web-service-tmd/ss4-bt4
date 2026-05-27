# BT4 - PUT và DELETE trong Spring Boot REST API

## 1. Bối cảnh

Hệ thống quản lý kho hàng cần hoàn thiện CRUD API cho sản phẩm.

Các API cần có:

```http
GET /api/v1/products
POST /api/v1/products
PUT /api/v1/products/{productId}
DELETE /api/v1/products/{productId}
```

---

## 2. Phân tích lỗi của Junior dev

Junior dev viết:

```java
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) {
    ...
}
```

Đoạn khai báo trên có ít nhất 2 lỗi chính.

---

## 3. Lỗi 1: Dùng sai HTTP Method

Junior dev dùng:

```java
@PostMapping
```

Trong khi nghiệp vụ là cập nhật sản phẩm.

Cập nhật toàn bộ tài nguyên phải dùng:

```java
@PutMapping
```

Vì:

- `POST` thường dùng để tạo mới tài nguyên.
- `PUT` dùng để cập nhật hoặc thay thế toàn bộ tài nguyên theo ID.
- Endpoint có `{productId}` nghĩa là đang thao tác trên một sản phẩm cụ thể.

Khai báo đúng:

```java
@PutMapping("/{productId}")
```

---

## 4. Lỗi 2: URL bị lặp hoặc không chuẩn nếu controller đã có @RequestMapping

Nếu controller đã khai báo:

```java
@RequestMapping("/api/v1/products")
```

thì method bên trong không nên viết:

```java
@PostMapping("/products/{productId}")
```

Vì URL cuối cùng sẽ thành:

```http
/api/v1/products/products/{productId}
```

Đây là endpoint dư chữ `products`.

Khai báo đúng nên là:

```java
@PutMapping("/{productId}")
```

---

## 5. Lỗi 3: Chưa thể hiện xử lý trường hợp productId không tồn tại

Method trả về trực tiếp:

```java
public Product updateProduct(...)
```

Nếu không tìm thấy sản phẩm, rất dễ trả về `null` kèm HTTP 200 OK.

Điều này không đúng, vì client sẽ hiểu nhầm request thành công.

Nên dùng:

```java
ResponseEntity<?>
```

để trả về:

```http
404 Not Found
```

kèm thông báo lỗi rõ ràng.

---

## 6. Kết luận

Khai báo đúng nên là:

```java
@PutMapping("/{productId}")
public ResponseEntity<?> updateProduct(
        @PathVariable String productId,
        @RequestBody Product request
) {
    ...
}
```

---

## 7. Quy tắc nghiệp vụ

### Cập nhật sản phẩm

```http
PUT /api/v1/products/{productId}
```

- Cập nhật toàn bộ thông tin sản phẩm.
- Nếu tồn tại: trả về sản phẩm sau khi cập nhật.
- Nếu không tồn tại: trả về lỗi phù hợp.

### Xóa sản phẩm

```http
DELETE /api/v1/products/{productId}
```

- Xóa sản phẩm theo ID.
- Nếu tồn tại: trả về thông báo xác nhận.
- Nếu không tồn tại: trả về lỗi phù hợp.