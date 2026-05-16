package com.cn.cnEvent.dal;

import com.cn.cnEvent.entity.EventScheduleDetail;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import java.util.List;

@Repository
public class EventScheduleDetailDALImpl implements EventScheduleDetailDAL {

    @Autowired
    EntityManager em;

    @Override
    public EventScheduleDetail getEventDetailById(long id) {
        Session session = em.unwrap(Session.class);
        EventScheduleDetail  eventScheduleDetail = session.get(EventScheduleDetail.class, id);
        return eventScheduleDetail;
    }

    @Override
    public List<EventScheduleDetail> getallevent() {
        Session session = em.unwrap(Session.class);
        return session
                .createQuery("from EventScheduleDetail", EventScheduleDetail.class)
                .getResultList();
    }

    @Override
    public String createEventScheduleDetail(EventScheduleDetail eventScheduleDetail) {
        Session session = em.unwrap(Session.class);
        session.save(eventScheduleDetail);
        return "saved successfully";
    }
    public EventScheduleDetail getByEventId(Long eventId) {

        Session session = em.unwrap(Session.class);

        String hql = "from EventScheduleDetail e where e.event.id = :eventId";

        return session.createQuery(hql, EventScheduleDetail.class)
                .setParameter("eventId", eventId)
                .uniqueResult();
    }
}
