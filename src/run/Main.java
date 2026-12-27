package run;

import business.RoomBookingBusiness;
import entities.RoomBooking;

import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        RoomBookingBusiness roomBookingBusiness = new RoomBookingBusiness();
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("""
                    ================= HOTEL BOOKING MANAGEMENT =================
                    1. Danh sách tất cả phiếu đặt phòng
                    2. Thêm mới phiếu đặt phòng
                    3. Cập nhật thông tin phiếu đặt phòng
                    4. Xóa phiếu đặt phòng
                    5. Tìm kiếm phiếu đặt phòng theo loại phòng
                    6. Tìm kiếm phiếu đặt phòng theo tên khách hàng
                    7. Thoát
                    """);
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    List<RoomBooking> roomBookings = roomBookingBusiness.getAllRoomBooking();

                    if(roomBookings.isEmpty()){
                        System.err.println("Danh sach dang trong");
                    }else {
                        roomBookings.forEach(
                                e -> e.displayData()
                        );
                    }
                    break;
                case 2:
                    RoomBooking roomBooking = new RoomBooking();
                    roomBooking.inputData(sc);
                    roomBookingBusiness.addRoomBooking(roomBooking);
                    break;
                case 3:
                    System.out.println("Nhap id muon sua: ");

                    int idUpdate = Integer.parseInt(sc.nextLine());

                    RoomBooking roomBookingUpdate =roomBookingBusiness.getAllRoomBooking()
                            .stream().filter(e -> e.getBookingId() == idUpdate)
                            .findFirst().orElse(null);

                    if (roomBookingUpdate != null){
                        roomBookingUpdate.inputData(sc);
                        roomBookingBusiness.updateRoomBooking(roomBookingUpdate);
                    }
                    break;
                case 4:
                    System.out.println("Nhap id muon xoa: ");
                    int idDelete = Integer.parseInt(sc.nextLine());

                    roomBookingBusiness.deleteRoomBooking(idDelete);
                    break;
                case 5:
                    System.out.println("Nhap vao loai phong muon tim kiem (Standard | Deluxe | Suite): ");
                    String roomType = sc.nextLine();

                    List<RoomBooking> resultRoomType = roomBookingBusiness.searchByRoomType(roomType);
                    resultRoomType.forEach(
                            e -> e.displayData()
                    );
                    break;
                case 6:
                    System.out.println("Nhap vao ten khach hang muon tim kiem : ");
                    String customerName = sc.nextLine();

                    List<RoomBooking> resultCustomerName = roomBookingBusiness.searchByCustomerName(customerName);
                    resultCustomerName.forEach(
                            e -> e.displayData()
                    );
                    break;
                case 7:
                    System.exit(0);
                    break;
            }
        }while (true);
    }
}
