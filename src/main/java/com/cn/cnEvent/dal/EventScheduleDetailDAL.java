package com.cn.cnEvent.dal;

import com.cn.cnEvent.entity.EventScheduleDetail;

import java.util.List;

public interface EventScheduleDetailDAL {
    EventScheduleDetail getEventDetailById(long id);

    List<EventScheduleDetail> getallevent();

    String createEventScheduleDetail(EventScheduleDetail eventScheduleDetail);

    EventScheduleDetail getByEventId(Long id);
}
