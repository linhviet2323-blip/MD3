package business;

import entities.RoomBooking;
import utils.ConnectDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomBookingBusiness {
    public List<RoomBooking> getAllRoomBooking(){
        List<RoomBooking> list =new ArrayList<>();
        try (
                Connection con = ConnectDB.openConnection();
                CallableStatement ctst = con.prepareCall("{CALL proc_get_all_booking()}")
                ) {
            ResultSet rs = ctst.executeQuery();
            while (rs.next()){
                RoomBooking roomBooking = new RoomBooking(
                        rs.getInt("booking_id"),
                        rs.getString("customer_name"),
                        rs.getString("room_type"),
                        rs.getTimestamp("check_in_date").toLocalDateTime(),
                        rs.getTimestamp("check_out_date").toLocalDateTime(),
                        rs.getDouble("total_price"),
                        rs.getString("status")
                );
                list.add(roomBooking);
            }
        }catch (SQLException ex){
            System.err.println(ex.getMessage());
        }
        return list;
    }


    public void addRoomBooking(RoomBooking roomBooking){
        try (
                Connection con = ConnectDB.openConnection();
                CallableStatement ctst = con.prepareCall("{CALL proc_add_booking(?,?,?,?,?)}")
                ) {
            ctst.setString(1,roomBooking.getCustomerName());
            ctst.setString(2,roomBooking.getRoomType());
            ctst.setTimestamp(3, Timestamp.valueOf(roomBooking.getCheckInDate()));
            ctst.setTimestamp(4, Timestamp.valueOf(roomBooking.getCheckOutDate()));
            ctst.setDouble(5,roomBooking.getTotalPrice());

            int row = ctst.executeUpdate();
            if (row != 0){
                System.out.println("Them moi thanh cong");
            }else {
                System.out.println("Them moi that bai");
            }
        }catch (SQLException ex){
            System.err.println(ex.getMessage());
        }
    }

    public void updateRoomBooking(RoomBooking roomBooking){
        try (
                Connection con = ConnectDB.openConnection();
                CallableStatement ctst = con.prepareCall("{CALL proc_update_booking(?,?,?,?,?,?)}")
        ) {
            ctst.setInt(1,roomBooking.getBookingId());
            ctst.setString(2,roomBooking.getCustomerName());
            ctst.setString(3,roomBooking.getRoomType());
            ctst.setTimestamp(4, Timestamp.valueOf(roomBooking.getCheckInDate()));
            ctst.setTimestamp(5, Timestamp.valueOf(roomBooking.getCheckOutDate()));
            ctst.setDouble(6,roomBooking.getTotalPrice());

            int row = ctst.executeUpdate();
            if (row != 0){
                System.out.println("Cap nhap thanh cong");
            }else {
                System.out.println("Cap nhap that bai");
            }
        }catch (SQLException ex){
            System.err.println(ex.getMessage());
        }
    }

    public void deleteRoomBooking(int id){
        try(
                Connection con = ConnectDB.openConnection();
                CallableStatement ctst = con.prepareCall("{CALL proc_delete_booking(?)}")
                ) {
                ctst.setInt(1,id);
            int row = ctst.executeUpdate();
            if (row != 0){
                System.out.println("Xoa thanh cong");
            }else {
                System.out.println("Xoa that bai");
            }
        }catch (SQLException ex){
            System.err.println(ex.getMessage());
        }
    }
    public List<RoomBooking> searchByRoomType(String roomType){
        List<RoomBooking> list =new ArrayList<>();
        try (
                Connection con = ConnectDB.openConnection();
                CallableStatement ctst = con.prepareCall("{CALL proc_get_booking_by_room_type(?)}")
        ) {
            ctst.setString(1, roomType);
            ResultSet rs = ctst.executeQuery();
            while (rs.next()){
                RoomBooking roomBooking = new RoomBooking(
                        rs.getInt("booking_id"),
                        rs.getString("customer_name"),
                        rs.getString("room_type"),
                        rs.getTimestamp("check_in_date").toLocalDateTime(),
                        rs.getTimestamp("check_out_date").toLocalDateTime(),
                        rs.getDouble("total_price"),
                        rs.getString("status")
                );
                list.add(roomBooking);
            }
        }catch (SQLException ex){
            System.err.println(ex.getMessage());
        }
        return list;
    }

    public List<RoomBooking> searchByCustomerName(String customerName){
        List<RoomBooking> list =new ArrayList<>();
        try (
                Connection con = ConnectDB.openConnection();
                CallableStatement ctst = con.prepareCall("{CALL proc_search_by_customer_name(?)}")
        ) {
            ctst.setString(1, customerName);
            ResultSet rs = ctst.executeQuery();
            while (rs.next()){
                RoomBooking roomBooking = new RoomBooking(
                        rs.getInt("booking_id"),
                        rs.getString("customer_name"),
                        rs.getString("room_type"),
                        rs.getTimestamp("check_in_date").toLocalDateTime(),
                        rs.getTimestamp("check_out_date").toLocalDateTime(),
                        rs.getDouble("total_price"),
                        rs.getString("status")
                );
                list.add(roomBooking);
            }
        }catch (SQLException ex){
            System.err.println(ex.getMessage());
        }
        return list;
    }
}

