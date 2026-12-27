package entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class RoomBooking {
    private int bookingId;
    private String customerName;
    private String roomType;
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private Double totalPrice;
    private String status;

    public RoomBooking() {
    }

    public RoomBooking(int bookingId, String customerName, String roomType, LocalDateTime checkInDate, LocalDateTime checkOutDate, Double totalPrice, String status) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public LocalDateTime getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDateTime checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDateTime getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDateTime checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void inputData(Scanner sc){
        this.customerName = getCustomerName(sc);
        this.roomType = getRoomType(sc);
        this.checkInDate = getCheckIn(sc);
        this.checkOutDate = getCheckOut(sc);
        this.totalPrice = getTotalPrice(sc);
    }

    public String getCustomerName(Scanner sc){
        System.out.println("Nhap ten khach hang: ");
        do {
            String name = sc.nextLine();
            if (name != null && name.trim().isEmpty()){
                System.err.println("Vui long khong duoc de trong!");
            }else {
                return name;
            }

        }while (true);
    }

    public String getRoomType(Scanner sc){
        System.out.println("Nhap loai phong (Standard | Deluxe | Suite): ");
        do {
            String roomType = sc.nextLine().trim();
            if (roomType.trim().isEmpty()){
                System.err.println("Vui long khong duoc de trong!");
            }else {
                if (roomType.equals("Standard") || roomType.equals("Deluxe") || roomType.equals("Suite")){
                    return roomType;
                }else {
                    System.err.println("Yeu cau nhap dung loai phong !!!");
                }
            }

        }while (true);
    }

    public LocalDateTime getCheckIn(Scanner sc){
        System.out.println("Ngay nhan phong (dd/MM/yyyy HH:mm:ss): ");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        do {
            String checkIn = sc.nextLine();
            try {
                return LocalDateTime.parse(checkIn, fmt);
            }catch (DateTimeParseException ex){
                System.err.println("Vui long nhap dung dinh dang!!!");
            }
        }while (true);
    }

    public LocalDateTime getCheckOut(Scanner sc){
        System.out.println("Ngay tra phong (dd/MM/yyyy HH:mm:ss): ");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        do {
            String checkOut = sc.nextLine().trim();
            try {
                LocalDateTime check = LocalDateTime.parse(checkOut, fmt);
                if (check.isBefore(this.checkInDate)){
                    System.err.println("Ngay tra phong phai lon hon ngay nhan phong");
                }else {
                    return  check;
                }
            }catch (DateTimeParseException ex){
                System.err.println("Vui long nhap dung dinh dang!!!");
            }
        }while (true);
    }

    public Double getTotalPrice(Scanner sc){
        System.out.println("Nhap vao tong so tien: ");
        do {
            try {
                double totalPrice = Double.parseDouble(sc.nextLine());
                if (totalPrice <= 0){
                    System.err.println("Tong so tien phai lon 0 !!!");
                }else {
                    return totalPrice;
                }
            }catch (NumberFormatException e){
                System.err.println("Vui long nhap dung dinh dang !!!");
            }
        }while (true);
    }
    public void displayData(){
        System.out.println("Id: "+this.bookingId);
        System.out.println("Customer Name: "+this.customerName);
        System.out.println("Room Type: "+this.roomType);
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Check In Date: "+this.checkInDate.format(f));
        System.out.println("Check Out Date: "+this.checkOutDate.format(f));
        System.out.println("Total Price: "+this.totalPrice);
        System.out.println("Status: "+this.status);
    }
}
