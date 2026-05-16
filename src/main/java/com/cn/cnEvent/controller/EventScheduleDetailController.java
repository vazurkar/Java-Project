package com.cn.cnEvent.controller;

import com.cn.cnEvent.entity.EventScheduleDetail;
import com.cn.cnEvent.service.EventScheduleDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventScheduleDetail")
public class EventScheduleDetailController {

    @Autowired
    EventScheduleDetailService eventScheduleDetailService;

    @GetMapping("/{id}")
    public EventScheduleDetail getEventDetailById(@PathVariable long id){
       return eventScheduleDetailService.getEventDetailById(id);
    }

    @GetMapping("/all")
    public List<EventScheduleDetail> getAllEvents(){
            return eventScheduleDetailService.getallEvents();
    }

    @PostMapping("/save")
    public String createEventScheduleDetail(@RequestBody EventScheduleDetail eventScheduleDetail){
      return  eventScheduleDetailService.createEventScheduleDetail(eventScheduleDetail);

    }
}
