package src.collection;

public class LinkedList {
}


// Node cuoi địa chỉ luôn trỏ tới giá trị null
// không quan tâm size
// Thành phần: head, node , tail
// Loại: nhiều , Singly and Doubly -->quan tâm
// Singly ít bộ nhớ, code dễ, không truy vấn ngược
// Doubly 2x bộ nhớ, truy vấn ngược
// Lưu ý : không có index
// Insert
/*
 Singly
 + pointer trỏ vào
 + head (O1)
 + middle(On)
 Doubly
 + 2 pointer ( next và prev)
 + head (O1)
 + middle(On)
 */

// Remove
/*
    Singly
    + tạo 2 pointer
    + dịch cả 2 pointer lên -> check value
    + pointer temp mà pointer 2 đang trỏ -> dich pointer 2 lên
    + xóa pointer temp
    + tail (On)
    Doubly
    + tail (O1)
    + bắt đầu từ head dịch pointer lên muốn xóa dừng
 */
