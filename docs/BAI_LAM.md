# Bai 1 - Thanh toan don hang

## Phan 1 - Phan tich logic

Code cu mo `Session` nhung khong tao `Transaction` ro rang. Khi goi `session.update(order)`, thay doi co the bi flush/commit rieng le theo co che auto-commit cua JDBC hoac thoi diem Hibernate dong bo du lieu. Sau do he thong nem loi truoc khi tru tien vi, catch chi in loi va khong rollback. Ket qua la order co the da thanh `PAID`, trong khi wallet chua bi tru tien.

Vong doi Transaction dang thieu:

- `Transaction tx = session.beginTransaction()`
- `tx.commit()` sau khi ca hai buoc thanh cong
- `tx.rollback()` trong `catch` neu co bat ky loi nao

## Phan 2 - Thuc thi

Xem code trong `src/main/java/com/rikkei/ecommerce/service/PaymentService.java`.
