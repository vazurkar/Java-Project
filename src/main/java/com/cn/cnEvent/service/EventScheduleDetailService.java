package com.cn.cnEvent.service;

import com.cn.cnEvent.dal.EventScheduleDetailDAL;
import com.cn.cnEvent.entity.Event;
import com.cn.cnEvent.entity.EventScheduleDetail;
import com.cn.cnEvent.exception.ElementAlreadyExistException;
import com.cn.cnEvent.exception.InvalidInputException;
import com.cn.cnEvent.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class EventScheduleDetailService {

    @Autowired
    EventScheduleDetailDAL eventScheduleDetailDAL;

    @Transactional
    public EventScheduleDetail getEventDetailById(long id) {

        EventScheduleDetail eventScheduleDetail = eventScheduleDetailDAL.getEventDetailById(id);

        if(eventScheduleDetail==null){
            throw new NotFoundException("No event detail found with id:  "+id);
        }

       return eventScheduleDetail;
    }

    @Transactional
    public List<EventScheduleDetail> getallEvents() {
        List<EventScheduleDetail> list =  eventScheduleDetailDAL.getallevent();
        if(list == null){
            throw new NotFoundException("No events found");
        }

        return list;
    }

    @Transactional
    public String createEventScheduleDetail (EventScheduleDetail newEventScheduleDetail){
        List<EventScheduleDetail> allEventScheduleDetail = getallEvents();
        for(EventScheduleDetail  eventScheduleDetail : allEventScheduleDetail ){
            if(eventScheduleDetail.getId() == newEventScheduleDetail.getId()){
                throw new ElementAlreadyExistException("Event detail already exist");
            }
        }
        try{
            return eventScheduleDetailDAL.createEventScheduleDetail(newEventScheduleDetail);

        }
        catch(Exception e){
            throw new InvalidInputException("Event detail already exist");
        }
    }
}
