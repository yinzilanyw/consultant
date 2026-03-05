package edu.hit.consultant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.hit.consultant.mapper.ReservationMapper;
import edu.hit.consultant.pojo.Reservation;

@Service
public class ReservationService {
    @Autowired
    private ReservationMapper reservationMapper;

    // 1.添加预约信息的方法
    public void insert(Reservation reservation) {
        reservationMapper.insert(reservation);
    }

    // 2.查询预约信息的方法(根据手机号查询)
    public Reservation findByPhone(String phone) {
        return reservationMapper.findByPhone(phone);
    }
}
